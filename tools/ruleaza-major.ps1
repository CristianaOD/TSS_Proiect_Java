param(
    [Parameter(Mandatory)] [string] $MajorHome,
    [Parameter(Mandatory)] [string] $Jdk11Home,
    [Parameter(Mandatory)] [string[]] $JUnitConsoleJar
)

$ErrorActionPreference = 'Stop'
$MajorHome = (Resolve-Path -LiteralPath $MajorHome).Path
$Jdk11Home = (Resolve-Path -LiteralPath $Jdk11Home).Path
$junitClasspath = (Resolve-Path -LiteralPath $JUnitConsoleJar).Path -join [IO.Path]::PathSeparator
$compiler = Join-Path $Jdk11Home 'bin/javac.exe'
$java = Join-Path $Jdk11Home 'bin/java.exe'
$project = Split-Path -Parent $PSScriptRoot
$runId = (Get-Date -Format 'yyyyMMdd-HHmmss') + '-' + $PID
$work = Join-Path $project "target/major/$runId"
$main = Join-Path $work 'classes'
$tests = Join-Path $work 'test-classes'
New-Item -ItemType Directory -Path $main,$tests -Force | Out-Null

$mainSource = Join-Path $project 'src/main/java/tss/PatratPerfect.java'
$testsSource = Get-ChildItem -LiteralPath (Join-Path $project 'src/test/java/tss') -Filter '*Test.java'
$runner = Join-Path $PSScriptRoot 'RuleazaMajor.java'
$mutator = Join-Path $MajorHome 'lib/major.jar'
$runtime = Join-Path $MajorHome 'lib/major-rt.jar'
Copy-Item -LiteralPath (Join-Path $MajorHome 'mml/all.mml.bin') -Destination $work

$opens = 'api','code','comp','file','jvm','main','processing','tree','util' | ForEach-Object {
    "-J--add-opens=jdk.compiler/com.sun.tools.javac.$_=ALL-UNNAMED"
}
Push-Location $work
try {
    & $compiler @opens '-encoding' 'UTF-8' '-cp' $mutator '-Xplugin:MajorPlugin mml:all.mml.bin strict.checks' '-d' $main $mainSource
    if ($LASTEXITCODE -ne 0) { throw 'Generarea mutanților Major a eșuat.' }

    $classpath = @($main, $runtime, $junitClasspath) -join [IO.Path]::PathSeparator
    $sources = @($runner) + $testsSource.FullName
    & $compiler '-encoding' 'UTF-8' '-cp' $classpath '-d' $tests @sources
    if ($LASTEXITCODE -ne 0) { throw 'Compilarea testelor JUnit a eșuat.' }

    $classpath = @($tests, $classpath) -join [IO.Path]::PathSeparator
    & $java '-cp' $classpath 'RuleazaMajor' 'mutants.log' 'matrice.csv'
    if ($LASTEXITCODE -ne 0) { throw 'Rularea mutanților Major a eșuat.' }
    Write-Output "Rezultatele Major se află în $work"
}
finally {
    Pop-Location
}

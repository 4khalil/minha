p = 'android/app/build.gradle'
s = open(p).read()
old = '    buildTypes {\n        release {\n'
new = '''    signingConfigs {
        release {
            storeFile file(System.getenv("KS_FILE"))
            storePassword System.getenv("KS_PASS")
            keyAlias System.getenv("KS_ALIAS")
            keyPassword System.getenv("KS_KEYPASS")
        }
    }
    buildTypes {
        release {
            signingConfig signingConfigs.release
'''
assert old in s, "buildTypes block not found"
open(p, 'w').write(s.replace(old, new, 1))

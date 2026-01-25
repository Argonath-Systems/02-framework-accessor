import os
import urllib.request

base_dir = os.getcwd()
wrapper_dir = os.path.join(base_dir, ".mvn", "wrapper")
os.makedirs(wrapper_dir, exist_ok=True)

urls = {
    "mvnw": "https://raw.githubusercontent.com/apache/maven-wrapper/master/mvnw",
    "mvnw.cmd": "https://raw.githubusercontent.com/apache/maven-wrapper/master/mvnw.cmd",
}

jar_url = "https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.3.2/maven-wrapper-3.3.2.jar"
jar_path = os.path.join(wrapper_dir, "maven-wrapper.jar")

# Download scripts
for name, url in urls.items():
    print(f"Downloading {name}...")
    try:
        urllib.request.urlretrieve(url, os.path.join(base_dir, name))
        print(f"Downloaded {name}")
    except Exception as e:
        print(f"Failed to download {name}: {e}")

# Download Jar
print(f"Downloading maven-wrapper.jar...")
try:
    urllib.request.urlretrieve(jar_url, jar_path)
    print(f"Downloaded maven-wrapper.jar")
except Exception as e:
    print(f"Failed to download jar: {e}")

# Create properties
props_content = "distributionUrl=https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.6/apache-maven-3.9.6-bin.zip\nwrapperUrl=https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.3.2/maven-wrapper-3.3.2.jar"
with open(os.path.join(wrapper_dir, "maven-wrapper.properties"), "w") as f:
    f.write(props_content)
    print("Created maven-wrapper.properties")

print("Done.")
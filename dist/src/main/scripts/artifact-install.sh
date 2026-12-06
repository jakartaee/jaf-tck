#!/usr/bin/env bash
#
# Copyright (c) 2026 Contributors to the Eclipse Foundation
#
# This program and the accompanying materials are made available under the
# terms of the Eclipse Public License v. 2.0, which is available at
# http://www.eclipse.org/legal/epl-2.0.
#
# This Source Code may also be made available under the following Secondary
# Licenses when the conditions for such availability set forth in the
# Eclipse Public License v. 2.0 are satisfied: GNU General Public License,
# version 2 with the GNU Classpath Exception, which is available at
# https://www.gnu.org/software/classpath/license.html.
#
# SPDX-License-Identifier: EPL-2.0 OR GPL-2.0 WITH Classpath-exception-2.0
#

##script to install the artifact directory contents into a local maven repository

# This script is distributed alongside the artifacts, so operate from its directory
cd "$(dirname "${BASH_SOURCE[0]}")" || exit 1

if [[ $1 =~ ^[0-9]+\.[0-9]+\.[0-9]+.*$ ]]; then
  VERSION="$1"
else
  # Derive the version from the project parent pom file name:
  # jakarta.activation-tck-<version>.pom
  VERSION=""
  for f in jakarta.activation-tck-*.pom; do
    [[ -e $f ]] || continue
    VERSION="${f#jakarta.activation-tck-}"
    VERSION="${VERSION%.pom}"
    break
  done
  if [[ -z $VERSION ]]; then
    echo "Unable to determine TCK version: no jakarta.activation-tck-<version>.pom found in $(pwd)" >&2
    exit 1
  fi
fi

API_VERSION="$(grep -m 1 -oE '<activation-api.version>[^<]*</activation-api.version>' "jakarta.activation-tck-$VERSION.pom" | cut -d'>' -f2 | cut -d'<' -f1)"

# Jakarta Activation API jar
mvn org.apache.maven.plugins:maven-install-plugin:3.2.0:install-file \
-Dfile=jakarta.activation-api-"$API_VERSION".jar -DgroupId=jakarta.activation \
-DartifactId=jakarta.activation-api -Dversion="$API_VERSION" -Dpackaging=jar

# TCK parent pom
mvn org.apache.maven.plugins:maven-install-plugin:3.2.0:install-file \
-Dfile=jakarta.activation-tck-"$VERSION".pom -DgroupId=jakarta.activation \
-DartifactId=jakarta.activation-tck -Dversion="$VERSION" -Dpackaging=pom

# TCK common pom
mvn org.apache.maven.plugins:maven-install-plugin:3.2.0:install-file \
-Dfile=jakarta.activation-tck-common-"$VERSION".pom -DgroupId=jakarta.activation \
-DartifactId=jakarta.activation-tck-common -Dversion="$VERSION" -Dpackaging=pom

# TCK common jar
mvn org.apache.maven.plugins:maven-install-plugin:3.2.0:install-file \
-Dfile=jakarta.activation-tck-common-"$VERSION".jar -DgroupId=jakarta.activation \
-DartifactId=jakarta.activation-tck-common -Dversion="$VERSION" -Dpackaging=jar

# TCK common sources jar
mvn org.apache.maven.plugins:maven-install-plugin:3.2.0:install-file \
-Dfile=jakarta.activation-tck-common-"$VERSION"-sources.jar -DgroupId=jakarta.activation \
-DartifactId=jakarta.activation-tck-common-sources -Dversion="$VERSION" -Dpackaging=jar

# TCK tests pom
mvn org.apache.maven.plugins:maven-install-plugin:3.2.0:install-file \
-Dfile=jakarta.activation-tck-tests-"$VERSION".pom -DgroupId=jakarta.activation \
-DartifactId=jakarta.activation-tck-tests -Dversion="$VERSION" -Dpackaging=pom

# TCK tests jar
mvn org.apache.maven.plugins:maven-install-plugin:3.2.0:install-file \
-Dfile=jakarta.activation-tck-tests-"$VERSION".jar -DgroupId=jakarta.activation \
-DartifactId=jakarta.activation-tck-tests -Dversion="$VERSION" -Dpackaging=jar

# TCK tests sources jar
mvn org.apache.maven.plugins:maven-install-plugin:3.2.0:install-file \
-Dfile=jakarta.activation-tck-tests-"$VERSION"-sources.jar -DgroupId=jakarta.activation \
-DartifactId=jakarta.activation-tck-tests-sources -Dversion="$VERSION" -Dpackaging=jar

# TCK tests pluggability pom
mvn org.apache.maven.plugins:maven-install-plugin:3.2.0:install-file \
-Dfile=jakarta.activation-tck-tests-pluggability-"$VERSION".pom -DgroupId=jakarta.activation \
-DartifactId=jakarta.activation-tck-tests-pluggability -Dversion="$VERSION" -Dpackaging=pom

# TCK tests pluggability jar
mvn org.apache.maven.plugins:maven-install-plugin:3.2.0:install-file \
-Dfile=jakarta.activation-tck-tests-pluggability-"$VERSION".jar -DgroupId=jakarta.activation \
-DartifactId=jakarta.activation-tck-tests-pluggability -Dversion="$VERSION" -Dpackaging=jar

# TCK tests pluggability sources jar
mvn org.apache.maven.plugins:maven-install-plugin:3.2.0:install-file \
-Dfile=jakarta.activation-tck-tests-pluggability-"$VERSION"-sources.jar -DgroupId=jakarta.activation \
-DartifactId=jakarta.activation-tck-tests-pluggability-sources -Dversion="$VERSION" -Dpackaging=jar

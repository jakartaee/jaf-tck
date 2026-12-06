<!--
    Copyright (c) 2026 Contributors to the Eclipse Foundation.

    This program and the accompanying materials are made available under the
    terms of the Eclipse Public License v. 2.0, which is available at
    http://www.eclipse.org/legal/epl-2.0.

    This Source Code may also be made available under the following Secondary
    Licenses when the conditions for such availability set forth in the
    Eclipse Public License v. 2.0 are satisfied: GNU General Public License,
    version 2 with the GNU Classpath Exception, which is available at
    https://www.gnu.org/software/classpath/license.html.

    SPDX-License-Identifier: EPL-2.0 OR GPL-2.0 WITH Classpath-exception-2.0
-->

# Jakarta Activation TCK

The **Technology Compatibility Kit (TCK)** for the Jakarta Activation
specification. Jakarta Activation is a Jakarta EE standard for determining the
type of arbitrary data, encapsulating access to it, and discovering and
invoking the operations available on it.

The TCK **defines** the tests only — API tests, a signature test, and the
pluggability (SPI) tests. It contains no implementation; the tests are run
against a Jakarta Activation compatible implementation such as
[Angus Activation](https://projects.eclipse.org/projects/ee4j.angus).

## Build Requirements

- [Apache Maven](https://maven.apache.org/) **3.9.0 or newer**
- Java Development Kit **21+** to build
- Java Development Kit **17+** to run

## Build

The reactor compiles the tests, renders the user guide, and packages the distribution zip:

```sh
mvn -B clean install
```

The TCK can then be executed against a compatible implementation from the
`dist/target/stage/jakarta-activation-tck/bin/` project (this is a separate Maven project, not part of
the reactor above):

```sh
cd dist/target/stage/jakarta-activation-tck/bin
mvn -B clean verify
```

## License

* Most of the Jakarta Activation TCK project source code is licensed
under the [Eclipse Public License (EPL) v2.0](https://projects.eclipse.org/license/epl-2.0)
and [GNU General Public License (GPL) v2 with Classpath Exception](https://www.gnu.org/software/classpath/license.html);
see the license information at the top of each source file.
* The binary jar files published to the Maven repository are licensed
under the same licenses as the corresponding source code;
see the file `META-INF/LICENSE.md` in each jar file.

You’ll find the text of the licenses in the workspace in various `LICENSE.md` files.
Don’t let the presence of these license files in the workspace confuse you into thinking
that they apply to all files in the workspace.

You should always read the license file included with every download, and read
the license text included in every source file.

## Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md) for details. Contributions are made to
the Jakarta Activation project, an Eclipse EE4J specification project:

- A signed [Eclipse Contributor Agreement (ECA)](https://www.eclipse.org/legal/ECA.php)
  is required.
- Sign off every commit (`git commit -s`, the Developer Certificate of Origin).
- Open pull requests against the repository default branch and use the
  [issue templates](.github/ISSUE_TEMPLATE/) for bug reports and TCK challenges.

## Links
* [Jakarta Activation web site](https://jakartaee.github.io/jaf-api/)
* [Jakarta Activation Specification project](https://github.com/jakartaee/jaf-api)
* [Mailing list](https://accounts.eclipse.org/mailing-list/jaf-dev)
* [Eclipse Angus Activation project](https://eclipse-ee4j.github.io/angus-activation/)


<!--
    Copyright (c) 2026 Contributors to the Eclipse Foundation
    Copyright (c) 2018, 2023 Oracle and/or its affiliates. All rights reserved.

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

# Jakarta Activation Technology Compatibility Kit, Version ${tck.majorVersion}.${tck.minorVersion}

## Kit Contents

The Jakarta Activation, Version ${tck.majorVersion}.${tck.minorVersion} Technology Compatibility Kit
(TCK) includes the following items:

- **Jakarta Activation TCK tests signature, API, and pluggability tests:**

  - A **signature test** that checks that all of the public APIs are supported in the
    Jakarta Activation Version ${tck.majorVersion}.${tck.minorVersion} implementation that is being tested

  - **API tests** for all of the public APIs under the `jakarta.activation`,
    `jakarta.activation.spi` package

  - **Pluggability tests** for testing the SPI provider interface for supplying
    your own `MimeTypeRegistryProvider` and `MailcapRegistryProvider`

---

## TCK Facts

The test suite contains the following:

- 1 signature test
- 130 API tests
- 2 pluggability tests

---

## Platform Notes

The Jakarta Activation TCK tests have been built with JDK ${maven.compiler.release}
and tested with Java&trade; Platform, Standard Edition ${maven.compiler.release}+

The Jakarta Activation TCK tests have been run against the
following Jakarta Activation ${tck.majorVersion}.${tck.minorVersion} Compatible Implementations:

- ${tck.ci.name} ${tck.ci.version}

---

## Documentation

The HTML and PDF versions of the TCK User's Guide can be found in the `docs` folder.

Updated release notes may be available at the Jakarta EE Specification web site:
<${tck.spec.url}>

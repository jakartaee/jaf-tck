/*
 * Copyright (c) 2021 Oracle and/or its affiliates. All rights reserved.
 *
 * This program and the accompanying materials are made available under the
 * terms of the Eclipse Public License v. 2.0, which is available at
 * http://www.eclipse.org/legal/epl-2.0.
 *
 * This Source Code may also be made available under the following Secondary
 * Licenses when the conditions for such availability set forth in the
 * Eclipse Public License v. 2.0 are satisfied: GNU General Public License,
 * version 2 with the GNU Classpath Exception, which is available at
 * https://www.gnu.org/software/classpath/license.html.
 *
 * SPDX-License-Identifier: EPL-2.0 OR GPL-2.0 WITH Classpath-exception-2.0
 */

package javasoft.sqe.tests.jakarta.activation.Pluggability;

import java.io.IOException;

import jakarta.activation.MimetypesFileTypeMap;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Checks that a custom implementation of MimeTypeRegistryProvider can be loaded by SPI added
 * for JAF 2.1.
 */
public class MimeTypeRegistryProvider_Test {

    @Test
    public void test() throws IOException {
        MimetypesFileTypeMap mimetypes = new MimetypesFileTypeMap("MimeTypeRegistryProvider_Test");
        assertEquals("MIMEType/Pluggability_Test", mimetypes.getContentType("anything.anything"));
    }

}

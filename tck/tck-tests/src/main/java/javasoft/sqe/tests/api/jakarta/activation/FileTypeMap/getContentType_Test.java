/*
 * Copyright (c) 1997, 2023 Oracle and/or its affiliates. All rights reserved.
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

package javasoft.sqe.tests.api.jakarta.activation.FileTypeMap;

import jakarta.activation.FileTypeMap;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;

import com.sun.javatest.Status;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * FileTypeMap is an abstract class. The main functional testing is in the only provided concrete implementation,
 * MimetypesFileTypeMap, tested separately.<p> Create an instance of FileTypeMap, then use it to call getContentType()
 * api, with various {File|String} parameters. If this method returns a non-null string object then this testcase
 * passes, otherwise it fails.
 */

public class getContentType_Test {

    private static final String TESTFILE_NAME = "testfile.txt";

    @Test
    public void test() throws IOException {
        Status s = run();
        assertEquals(Status.PASSED, s.getType(), "Status " + s);
    }

    public Status run() {
        File fob = new File(TESTFILE_NAME);
        FileTypeMap ftm = FileTypeMap.getDefaultFileTypeMap();
        String content1 = ftm.getContentType(fob);        // API TEST

        if (content1 == null) {
            return Status.failed("getContentType() with File returned null");
        }

        String content2 = ftm.getContentType(TESTFILE_NAME);    // API TEST

        if (content2 == null) {
            return Status.failed("getContentType() with String returned null");
        }

        String content3 = ftm.getContentType(Paths.get(TESTFILE_NAME));    // API TEST

        if (content3 == null) {
            return Status.failed("getContentType() with Path returned null");
        }

        return Status.passed("getContentType() test succeeded");
    }

}

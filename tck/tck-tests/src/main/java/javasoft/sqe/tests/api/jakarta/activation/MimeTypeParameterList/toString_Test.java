/*
 * Copyright (c) 2026 Contributors to the Eclipse Foundation.
 * Copyright (c) 1997, 2021 Oracle and/or its affiliates. All rights reserved.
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

package javasoft.sqe.tests.api.jakarta.activation.MimeTypeParameterList;

import jakarta.activation.MimeTypeParameterList;

import com.sun.javatest.Status;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Create an instance of MimeTypeParameterList, then use it to call toString() method, if it returns a string
 * representation of this object, then this testcase passes, otherwise it fails.
 */

public class toString_Test {
    @Test
    public void testToStringTest() {
        Status s = toStringTest();
        assertEquals(Status.PASSED, s.getType(), "Status " + s);
    }

    public Status toStringTest() {
        try {
            MimeTypeParameterList mtpl1 = new MimeTypeParameterList(";charset=us-ascii;isoset=iso-9000;foo=abc");

            if (mtpl1 == null) {
                return Status.failed("Failed: to create MimeTypeParameterList object");
            }
            String tostr = mtpl1.toString();    // API TEST

            if (tostr == null) {
                return Status.failed("toString() returned unexpected null string.");
            }

            MimeTypeParameterList mtpl2 = new MimeTypeParameterList();

            if (mtpl2 == null) {
                return Status.failed("Failed: to create MimeTypeParameterList object");
            }

            tostr = mtpl2.toString();       // API TEST

            if (tostr == null) {
                return Status.failed("toString() returned unexpected null string.");
            }

        } catch (Exception ex) {
            return Status.failed("toString() threw " + ex.toString());
        }

        return Status.passed("toString() test succeeded");
    }

}

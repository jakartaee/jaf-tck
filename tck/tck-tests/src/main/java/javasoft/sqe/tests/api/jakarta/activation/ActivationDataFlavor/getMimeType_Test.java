/*
 * Copyright (c) 1996, 2021 Oracle and/or its affiliates. All rights reserved.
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

package javasoft.sqe.tests.api.jakarta.activation.ActivationDataFlavor;

import jakarta.activation.ActivationDataFlavor;

import com.sun.javatest.Status;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Create a ActivationDataFlavor object with mimeType. Then call getMimeType() api, if it returns the expected string
 * value then this testcase passes otherwise it fails.
 */

public class getMimeType_Test {

    @Test
    public void run() {
        Status s = testGetMimeType();
        assertEquals(Status.PASSED, s.getType(), "Status " + s);
    }

    // Tests for equals:
    private Status testGetMimeType() {
        String mimeType = "text/plain";

        ActivationDataFlavor adf = new ActivationDataFlavor(mimeType, "My DataFlavor");

        if (adf.getMimeType().equals(mimeType))        // API TEST
        {
            return Status.passed("getMimeType() test succeeded");
        } else {
            return Status.failed("getMimeType() test failed: " + adf.getMimeType() + " != " + mimeType);
        }
    }
}

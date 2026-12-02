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

package javasoft.sqe.tests.api.jakarta.activation.TestClasses;

import jakarta.activation.CommandInfo;

import java.io.IOException;

public class TestNoBeans {
    private static final String className =
            "javasoft.sqe.tests.api.jakarta.activation.TestClasses.TestCommandObject";
    private static final String verb = "view";

    public static Object test() throws IOException, ClassNotFoundException {
        CommandInfo cInfo = new CommandInfo(verb, className);
        return cInfo.getCommandObject(null, TestNoBeans.class.getClassLoader());
    }
}

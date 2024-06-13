# SPDX-License-Identifier: BSD-2-Clause-Patent
# SPDX-FileCopyrightText: Copyright (c) 2021 SoftAtHome
# This code is subject to the terms of the BSD-2+SAH Patent license.
# See LICENSE file for more details.

SUMMARY = "Small and flexible library to enable tracing and logging"
DESCRIPTION = "This library is created to provide a simple and flexible system wide tracing and debuging functionality. Allow dynamic trace control including tracezones" 

LICENSE += "SAH & BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=6985054d3f2d7dbde00e278406c8cda2"

SRC_URI = "git://gitlab.com/prpl-foundation/components/core/libraries/libsahtrace.git;protocol=https;nobranch=1"

SRCREV_kirkstone = "106a478922ba263b6fab0624afccd95744b0bdad"
SRCREV = "v1.14.0"
S = "${WORKDIR}/git"
inherit pkgconfig config-sah-trace

COMPONENT = "libsahtrace"

FILES_SOLIBSDEV = ""

FILES_${PN}-dev += "${includedir}/debug/*.h"
FILES_${PN} += "/lib/${COMPONENT}${SOLIBS}"
FILES_${PN} += "/lib/${COMPONENT}${SOLIBSDEV}"

INSANE_SKIP:${PN} += "dev-so"

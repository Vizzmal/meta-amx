# SPDX-License-Identifier: BSD-2-Clause-Patent
# SPDX-FileCopyrightText: Copyright (c) 2022 SoftAtHome
# This code is subject to the terms of the BSD-2+SAH Patent license.
# See LICENSE file for more details.

SUMMARY = "Module wrapper to enable tracing and logging"
DESCRIPTION = "Module wrapper for a small and flexible library to enable tracing and logging"

LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=cd9db409406fd4c7234d852479547016"

SRC_URI = "git://gitlab.com/prpl-foundation/components/core/modules/mod-sahtrace.git;protocol=https;nobranch=1 \
           "

SRCREV = "b2b06921ac2eb68eac3b60438462088a4fb8928e"
S = "${WORKDIR}/git"
inherit pkgconfig config-sah-trace

COMPONENT = "mod-sahtrace"

DEPENDS += "libsahtrace"
DEPENDS += "libamxc"
DEPENDS += "libamxo"
DEPENDS += "libamxd"

RDEPENDS_${PN} += "libsahtrace"
RDEPENDS_${PN} += "libamxc"
RDEPENDS_${PN} += "libamxo"
RDEPENDS_${PN} += "libamxd"

FILES_${PN} += "/usr/lib/amx/modules/mod-sahtrace.so"

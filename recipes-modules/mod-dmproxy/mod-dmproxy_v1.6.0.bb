# SPDX-License-Identifier: BSD-2-Clause-Patent
# SPDX-FileCopyrightText: Copyright (c) 2022 SoftAtHome
# This code is subject to the terms of the BSD-2+SAH Patent license.
# See LICENSE file for more details.

SUMMARY = "Module wrapper to proxy"
DESCRIPTION = "Module wrapper for proxy"

LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=f8eaa5ae328592b1346db42ce2936d90"
SRC_URI = "git://gitlab.com/prpl-foundation/components/core/modules/mod-dmproxy.git;protocol=https;nobranch=1"
           
SRCREV = "db0a46f961fbcfba12b40fa209722853c2cd4b3f"
S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix 

COMPONENT = "mod-dmproxy"


DEPENDS += "libamxc"
DEPENDS += "libamxp"
DEPENDS += "libamxo"
DEPENDS += "libamxd"
DEPENDS += "libamxb"
DEPENDS += "libsahtrace"

RDEPENDS_${PN} += "libamxc"
RDEPENDS_${PN} += "libamxp"
RDEPENDS_${PN} += "libamxo"
RDEPENDS_${PN} += "libamxd"
RDEPENDS_${PN} += "libamxb"
RDEPENDS_${PN} += "libsahtrace"

FILES_${PN} += "/usr/lib/amx/modules/mod-dmproxy.so"

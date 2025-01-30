SRC_URI = "git://gitlab.com/prpl-foundation/components/ambiorix/libraries/libamxb.git;protocol=https;nobranch=1"

SRCREV = "mainline-3.2_v0.1.1"
SRCREV_kirkstone = "ee0c0da0cfbc237ac18f551ea3b1c7c5ac22c6ce"
S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix

SUMMARY = "Bus agnostic C API (mediator)"
LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=f8eaa5ae328592b1346db42ce2936d90"

COMPONENT = "libamxb"

DEPENDS += "libamxc libamxp libamxd uriparser"
RDEPENDS_${PN} += "libamxc libamxp libamxd uriparser"

FILES_${PN}-dev += "${INCLUDEDIR}/amxb/*.h"
FILES_${PN} += "${LIBDIR}/${COMPONENT}${SOLIBS}"
FILES_${PN}-dev += "${LIBDIR}/${COMPONENT}${SOLIBSDEV}"

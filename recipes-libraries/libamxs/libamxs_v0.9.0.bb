SRC_URI = "git://gitlab.com/prpl-foundation/components/ambiorix/libraries/libamxs.git;protocol=https;nobranch=1"

SRCREV = "afd20b10a7b04a21074c940cdcff09daf7f959b2"
S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix

SUMMARY = "Data Model Synchronization C API"
LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=f8eaa5ae328592b1346db42ce2936d90"

COMPONENT = "libamxs"

DEPENDS += "libamxc libamxp libamxb"
RDEPENDS_${PN} += "libamxc libamxp libamxb"

FILES_${PN}-dev += "${INCLUDEDIR}/amxs/*.h"
FILES_${PN} += "${LIBDIR}/${COMPONENT}${SOLIBS}"
FILES_${PN}-dev += "${LIBDIR}/${COMPONENT}${SOLIBSDEV}"


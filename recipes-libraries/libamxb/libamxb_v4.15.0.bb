SRC_URI = "git://gitlab.com/prpl-foundation/components/ambiorix/libraries/libamxb.git;protocol=https;nobranch=1"

SRCREV = "5fbf403d459a9ef812480d374225ac9e3e8a0bcf"
S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix

SUMMARY = "Bus agnostic C API (mediator)"
LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=bb005226550a047f93eb1924998c2c2f"

COMPONENT = "libamxb"

DEPENDS += "libamxc libamxp libamxd uriparser"
RDEPENDS_${PN} += "libamxc libamxp libamxd uriparser"

FILES_${PN}-dev += "${INCLUDEDIR}/amxb/*.h"
FILES_${PN} += "${LIBDIR}/${COMPONENT}${SOLIBS}"
FILES_${PN}-dev += "${LIBDIR}/${COMPONENT}${SOLIBSDEV}"

SRC_URI = "git://gitlab.com/prpl-foundation/components/ambiorix/libraries/libamxm.git;protocol=https;nobranch=1"

SRCREV = "362dd9204fe0d719600fae19cb4bfe241ccd9388"
S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix

SUMMARY = "modularity api, simplifies creation of add-ons (plug-ins, modules)"
LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=f8eaa5ae328592b1346db42ce2936d90"

COMPONENT = "libamxm"

DEPENDS += "libamxc libamxp"
RDEPENDS_${PN} += "libamxc libamxp"

FILES_${PN}-dev += "${INCLUDEDIR}/amxm/*.h"
FILES_${PN} += "${LIBDIR}/${COMPONENT}${SOLIBS}"
FILES_${PN}-dev += "${LIBDIR}/${COMPONENT}${SOLIBSDEV}"

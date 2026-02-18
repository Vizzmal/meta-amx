

SRC_URI = "git://gitlab.com/prpl-foundation/components/ambiorix/modules/amxb_backends/amxb_ubus.git;protocol=https;nobranch=1"
SRCREV = "8d2190529eceb61ae4ba095785198e9ad825b433"
S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix

SUMMARY = "Ubus Backend"
LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=f8eaa5ae328592b1346db42ce2936d90"

COMPONENT = "mod-amxb-ubus"


DEPENDS += "libamxc"
DEPENDS += "libamxb"
DEPENDS += "libamxd"
DEPENDS += "libubus"

RDEPENDS_${PN} += "libamxc"
RDEPENDS_${PN} += "libamxb"
RDEPENDS_${PN} += "libamxd"
RDEPENDS_${PN} += "libubus"

FILES_${PN}-dev += "${INCLUDEDIR}/amxb_be_ubus/*.h"
FILES_${PN} += "/usr/bin/mods/amxb/${COMPONENT}.so"
FILES_${PN} += "${LIBDIR}/libamxb_ubus${SOLIBS}"
FILES_${PN}-dev += "${LIBDIR}/libamxb_ubus${SOLIBSDEV}"
FILES_${PN} += "${BINDIR}/forward_ubus_client.sh"
FILES_${PN} += "${BINDIR}/forward_ubus_server.sh"

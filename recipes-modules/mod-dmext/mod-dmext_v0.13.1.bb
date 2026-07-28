SRC_URI = "git://gitlab.com/prpl-foundation/components/core/modules/mod-dmext.git;protocol=https;nobranch=1"
           
SRCREV = "c42c402ec2c40a6cdbe912b91952c00ae5cbb885"
S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix 

SUMMARY = "Data model extension module"
LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=f8eaa5ae328592b1346db42ce2936d90"

COMPONENT = "mod-dmext"

DEPENDS += "libamxc libamxp libamxo libamxd libamxb"

FILES_${PN} += "${libdir}/amx/modules/${COMPONENT}${SOLIBSDEV}"
FILES_${PN} += "${libdir}/amx/modules/${COMPONENT}${SOLIBS}"

INSANE_SKIP:${PN} += "dev-so"

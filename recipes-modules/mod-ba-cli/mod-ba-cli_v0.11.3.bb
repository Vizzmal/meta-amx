
SUMMARY = "Bus Agnostic Interactive CLI"
SRC_URI = "git://gitlab.com/prpl-foundation/components/ambiorix/modules/amx_cli/mod-ba-cli.git;protocol=https;nobranch=1"

SRCREV = "v0.11.3"
S = "${WORKDIR}/git"
inherit pkgconfig config-ambiorix

LICENSE += "BSD-2-Clause-Patent"
LIC_FILES_CHKSUM += "file://LICENSE;md5=cd9db409406fd4c7234d852479547016"

COMPONENT = "mod-ba-cli"

DEPENDS += "libamxc"
DEPENDS += "libamxt"
DEPENDS += "libamxm"
DEPENDS += "libamxp"
DEPENDS += "libamxd"
DEPENDS += "libamxb"
DEPENDS += "libamxo"
DEPENDS += "libamxa"

do_install_append() {
    install -d ${D}/etc/amx/cli
    install -m 775 ${S}/config/rbus-cli.init ${D}/etc/amx/cli
    install -m 775 ${S}/config/rbus-cli.conf ${D}/etc/amx/cli
}

FILES_${PN} += "/usr/lib/amx/amx-cli/${COMPONENT}.so"
FILES_${PN} += "/etc/amx/cli/rbus-cli.init"
FILES_${PN} += "/etc/amx/cli/rbus-cli.conf"

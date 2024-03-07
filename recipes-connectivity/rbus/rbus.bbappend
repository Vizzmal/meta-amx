FILESEXTRAPATHS_prepend := "${THISDIR}/files:"

SRC_URI_append_turris += " file://0001-Added-wildcard-support-in-_get_parameter_names_handl.patch"

do_extpatch() {
    patch_files=$(find "${WORKDIR}/" -type f -name "*.patch" -maxdepth 1)

    git  -C ${EXTERNALSRC} reset --hard HEAD

    for patch in ${patch_files}; do
        if ! patch -p1 -N -s -d ${EXTERNALSRC} < ${patch}; then
            bberror "Failed to apply patch ${patch}"
            exit 1
        fi
    done
}

addtask extpatch before do_compile
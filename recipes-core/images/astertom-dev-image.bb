require astertom-core-image.bb

IMAGE_FEATURES:append = " \
    allow-empty-password \
    allow-root-login \
    empty-root-password \
    post-install-logging \
"

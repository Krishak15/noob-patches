package app.paresh.patches.photoroom.premium

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.bytecodePatch
import app.paresh.patches.photoroom.shared.Constants.COMPATIBILITY_PHOTOROOM

@Suppress("unused")
val photoroomPremiumPatch = bytecodePatch(
    name = "PhotoRoom Premium",
    description = "Unlocks premium features and subscriptions."
) {
    compatibleWith(COMPATIBILITY_PHOTOROOM)

    execute {

        /**
         * Force all entitlement checks to premium
         */
        EntitlementIsPremiumFingerprint.method.addInstructions(
            0,
            """
            const/4 v0, 0x1
            return v0
            """
        )

        /**
         * Force internal subscription active
         */
        HasInternalSubscriptionFingerprint.method.addInstructions(
            0,
            """
            const/4 v0, 0x1
            return v0
            """
        )

        /**
         * Disable feature premium requirement
         */
        GetRequiresPremiumFingerprint.method.addInstructions(
            0,
            """
            const/4 v0, 0x0
            return v0
            """
        )
    }
}
package app.noobpatches.photoroom.premium

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.methodCall
import app.morphe.patcher.string
import com.android.tools.smali.dexlib2.AccessFlags

object EntitlementIsPremiumFingerprint : Fingerprint(
    definingClass = "Lcom/photoroom/models/Team\$Entitlement\$Type;",
    name = "isPremium",
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = listOf(),
    filters = listOf(
        string("premium")
    )
)

object HasInternalSubscriptionFingerprint : Fingerprint(
    definingClass = "Lcom/photoroom/models/Team;",
    name = "hasInternalSubscription",
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = listOf(),
    filters = listOf(
        methodCall(
            definingClass = "Lcom/photoroom/models/Team\$Entitlement\$Type;",
            name = "isPremium"
        )
    )
)

object GetRequiresPremiumFingerprint : Fingerprint(
    name = "getRequiresPremium",
    returnType = "Z",
    accessFlags = listOf(AccessFlags.PUBLIC, AccessFlags.FINAL),
    parameters = listOf(),
    filters = listOf(
        string("requiresPremium")
    )
)
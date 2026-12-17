package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FaucetDrip: ImageVector
    get() {
        if (_FaucetDrip != null) {
            return _FaucetDrip!!
        }
        _FaucetDrip = ImageVector.Builder(
            name = "FaucetDrip",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 32f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineTo(96f, 64f)
                curveTo(78.3f, 64f, 64f, 78.3f, 64f, 96f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(96f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(-18.7f, 0f)
                curveToRelative(-8.5f, 0f, -16.6f, 3.4f, -22.6f, 9.4f)
                lineTo(128f, 224f)
                lineTo(32f, 224f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(100.1f, 0f)
                curveToRelative(20.2f, 29f, 53.9f, 48f, 91.9f, 48f)
                reflectiveCurveToRelative(71.7f, -19f, 91.9f, -48f)
                lineToRelative(36.1f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                curveToRelative(0f, -88.4f, -71.6f, -160f, -160f, -160f)
                lineToRelative(-32f, 0f)
                lineToRelative(-22.6f, -22.6f)
                curveToRelative(-6f, -6f, -14.1f, -9.4f, -22.6f, -9.4f)
                lineToRelative(-18.7f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(96f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-96f, 0f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                close()
                moveTo(436.8f, 455.4f)
                lineToRelative(-18.2f, 42.4f)
                curveToRelative(-1.8f, 4.1f, -2.7f, 8.6f, -2.7f, 13.1f)
                lineToRelative(0f, 1.2f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -1.2f)
                curveToRelative(0f, -4.5f, -0.9f, -8.9f, -2.7f, -13.1f)
                lineToRelative(-18.2f, -42.4f)
                curveToRelative(-1.9f, -4.5f, -6.3f, -7.4f, -11.2f, -7.4f)
                reflectiveCurveToRelative(-9.2f, 2.9f, -11.2f, 7.4f)
                close()
            }
        }.build()
        return _FaucetDrip!!
    }

@Suppress("ObjectPropertyName")
private var _FaucetDrip: ImageVector? = null

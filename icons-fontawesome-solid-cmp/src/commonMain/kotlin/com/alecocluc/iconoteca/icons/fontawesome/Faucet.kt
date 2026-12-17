package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Faucet: ImageVector
    get() {
        if (_Faucet != null) {
            return _Faucet!!
        }
        _Faucet = ImageVector.Builder(
            name = "Faucet",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(96f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-96f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(18.7f, 0f)
                curveToRelative(8.5f, 0f, 16.6f, 3.4f, 22.6f, 9.4f)
                lineToRelative(22.6f, 22.6f)
                lineToRelative(32f, 0f)
                curveToRelative(88.4f, 0f, 160f, 71.6f, 160f, 160f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-64f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-36.1f, 0f)
                curveToRelative(-20.2f, 29f, -53.9f, 48f, -91.9f, 48f)
                reflectiveCurveToRelative(-71.7f, -19f, -91.9f, -48f)
                lineTo(32f, 352f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(96f, 0f)
                lineToRelative(22.6f, -22.6f)
                curveToRelative(6f, -6f, 14.1f, -9.4f, 22.6f, -9.4f)
                lineToRelative(18.7f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(-96f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveTo(78.3f, 64f, 96f, 64f)
                lineToRelative(96f, 0f)
                close()
            }
        }.build()
        return _Faucet!!
    }

@Suppress("ObjectPropertyName")
private var _Faucet: ImageVector? = null

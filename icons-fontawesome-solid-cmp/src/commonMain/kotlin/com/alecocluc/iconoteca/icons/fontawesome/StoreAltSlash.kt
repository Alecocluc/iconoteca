package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.StoreAltSlash: ImageVector
    get() {
        if (_StoreAltSlash != null) {
            return _StoreAltSlash!!
        }
        _StoreAltSlash = ImageVector.Builder(
            name = "StoreAltSlash",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(41f, -24.9f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                reflectiveCurveTo(-2.3f, -0.3f, 7f, 9.1f)
                lineToRelative(528f, 528f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineToRelative(-57f, -57f)
                lineToRelative(0f, -190.3f)
                curveToRelative(26.8f, -1.9f, 48f, -24.3f, 48f, -51.6f)
                curveToRelative(0f, -8f, -1.9f, -16f, -5.5f, -23.2f)
                lineTo(497.7f, 67.4f)
                curveTo(486.8f, 45.7f, 464.7f, 32f, 440.4f, 32f)
                lineTo(135.6f, 32f)
                curveToRelative(-10.7f, 0f, -21f, 2.7f, -30.2f, 7.6f)
                lineTo(41f, -24.9f)
                close()
                moveTo(321.8f, 256f)
                lineTo(448f, 256f)
                lineTo(448f, 382.2f)
                lineTo(321.8f, 256f)
                close()
                moveTo(352f, 421.8f)
                lineToRelative(-64f, -64f)
                lineToRelative(0f, 10.2f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineToRelative(-128f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -112f)
                lineToRelative(58.2f, 0f)
                lineToRelative(-134.8f, -134.8f)
                lineToRelative(-29.9f, 59.9f)
                curveToRelative(-3.6f, 7.2f, -5.5f, 15.1f, -5.5f, 23.2f)
                curveToRelative(0f, 27.3f, 21.2f, 49.7f, 48f, 51.6f)
                lineTo(64f, 432f)
                curveToRelative(0f, 26.5f, 21.5f, 48f, 48f, 48f)
                lineToRelative(192f, 0f)
                curveToRelative(26.5f, 0f, 48f, -21.5f, 48f, -48f)
                lineToRelative(0f, -10.2f)
                close()
            }
        }.build()
        return _StoreAltSlash!!
    }

@Suppress("ObjectPropertyName")
private var _StoreAltSlash: ImageVector? = null

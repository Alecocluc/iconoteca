package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Scissors: ImageVector
    get() {
        if (_Scissors != null) {
            return _Scissors!!
        }
        _Scissors = ImageVector.Builder(
            name = "Scissors",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 256f)
                lineToRelative(-39.5f, 39.5f)
                curveToRelative(-12.6f, -4.9f, -26.2f, -7.5f, -40.5f, -7.5f)
                curveToRelative(-61.9f, 0f, -112f, 50.1f, -112f, 112f)
                reflectiveCurveToRelative(50.1f, 112f, 112f, 112f)
                reflectiveCurveToRelative(112f, -50.1f, 112f, -112f)
                curveToRelative(0f, -14.3f, -2.7f, -27.9f, -7.5f, -40.5f)
                lineTo(499.2f, 76.8f)
                curveToRelative(7.1f, -7.1f, 7.1f, -18.5f, 0f, -25.6f)
                curveToRelative(-28.3f, -28.3f, -74.1f, -28.3f, -102.4f, 0f)
                lineTo(256f, 192f)
                lineTo(216.5f, 152.5f)
                curveToRelative(4.9f, -12.6f, 7.5f, -26.2f, 7.5f, -40.5f)
                curveToRelative(0f, -61.9f, -50.1f, -112f, -112f, -112f)
                reflectiveCurveTo(0f, 50.1f, 0f, 112f)
                reflectiveCurveTo(50.1f, 224f, 112f, 224f)
                curveToRelative(14.3f, 0f, 27.9f, -2.7f, 40.5f, -7.5f)
                lineTo(192f, 256f)
                close()
                moveToRelative(97.9f, 97.9f)
                lineTo(396.8f, 460.8f)
                curveToRelative(28.3f, 28.3f, 74.1f, 28.3f, 102.4f, 0f)
                curveToRelative(7.1f, -7.1f, 7.1f, -18.5f, 0f, -25.6f)
                lineToRelative(-145.3f, -145.3f)
                lineToRelative(-64f, 64f)
                close()
                moveTo(64f, 112f)
                arcToRelative(48f, 48f, 0f, true, true, 96f, 0f)
                arcToRelative(48f, 48f, 0f, true, true, -96f, 0f)
                close()
                moveToRelative(48f, 240f)
                arcToRelative(48f, 48f, 0f, true, true, 0f, 96f)
                arcToRelative(48f, 48f, 0f, true, true, 0f, -96f)
                close()
            }
        }.build()
        return _Scissors!!
    }

@Suppress("ObjectPropertyName")
private var _Scissors: ImageVector? = null

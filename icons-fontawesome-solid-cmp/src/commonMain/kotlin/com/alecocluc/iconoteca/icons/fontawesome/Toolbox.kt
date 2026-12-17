package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Toolbox: ImageVector
    get() {
        if (_Toolbox != null) {
            return _Toolbox!!
        }
        _Toolbox = ImageVector.Builder(
            name = "Toolbox",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 56f)
                lineToRelative(0f, 40f)
                lineToRelative(160f, 0f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -4.4f, -3.6f, -8f, -8f, -8f)
                lineTo(184f, 48f)
                curveToRelative(-4.4f, 0f, -8f, 3.6f, -8f, 8f)
                close()
                moveTo(128f, 96f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -30.9f, 25.1f, -56f, 56f, -56f)
                lineTo(328f, 0f)
                curveToRelative(30.9f, 0f, 56f, 25.1f, 56f, 56f)
                lineToRelative(0f, 40f)
                lineToRelative(28.1f, 0f)
                curveToRelative(12.7f, 0f, 24.9f, 5.1f, 33.9f, 14.1f)
                lineToRelative(51.9f, 51.9f)
                curveToRelative(9f, 9f, 14.1f, 21.2f, 14.1f, 33.9f)
                lineToRelative(0f, 76.1f)
                lineToRelative(-136f, 0f)
                lineToRelative(0f, -16f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 16f)
                lineToRelative(-144f, 0f)
                lineToRelative(0f, -16f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveToRelative(-24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 16f)
                lineToRelative(-136f, 0f)
                lineToRelative(0f, -76.1f)
                curveToRelative(0f, -12.7f, 5.1f, -24.9f, 14.1f, -33.9f)
                lineToRelative(51.9f, -51.9f)
                curveToRelative(9f, -9f, 21.2f, -14.1f, 33.9f, -14.1f)
                lineTo(128f, 96f)
                close()
                moveTo(0f, 416f)
                lineToRelative(0f, -96f)
                lineToRelative(136f, 0f)
                lineToRelative(0f, 16f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -16f)
                lineToRelative(144f, 0f)
                lineToRelative(0f, 16f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -16f)
                lineToRelative(136f, 0f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 480f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                close()
            }
        }.build()
        return _Toolbox!!
    }

@Suppress("ObjectPropertyName")
private var _Toolbox: ImageVector? = null

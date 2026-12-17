package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ClipboardQuestion: ImageVector
    get() {
        if (_ClipboardQuestion != null) {
            return _ClipboardQuestion!!
        }
        _ClipboardQuestion = ImageVector.Builder(
            name = "ClipboardQuestion",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(311.4f, 32f)
                lineToRelative(8.6f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 352f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 96f)
                curveTo(0f, 60.7f, 28.7f, 32f, 64f, 32f)
                lineToRelative(8.6f, 0f)
                curveTo(83.6f, 12.9f, 104.3f, 0f, 128f, 0f)
                lineTo(256f, 0f)
                curveToRelative(23.7f, 0f, 44.4f, 12.9f, 55.4f, 32f)
                close()
                moveTo(248f, 112f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineTo(136f, 64f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(112f, 0f)
                close()
                moveTo(192f, 248f)
                curveToRelative(16.1f, 0f, 29.2f, 13.1f, 29.2f, 29.2f)
                curveToRelative(0f, 8.7f, -3.1f, 13.9f, -6.9f, 17.7f)
                curveToRelative(-4.5f, 4.4f, -10.7f, 7.5f, -16.8f, 9.5f)
                curveToRelative(-14.9f, 5f, -29.5f, 19.3f, -29.5f, 39.5f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                curveToRelative(11.5f, 0f, 21.2f, -8.1f, 23.5f, -19f)
                curveToRelative(19.2f, -7.1f, 53.7f, -26.3f, 53.7f, -71.8f)
                curveToRelative(0f, -42.6f, -34.6f, -77.2f, -77.2f, -77.2f)
                reflectiveCurveToRelative(-77.2f, 34.6f, -77.2f, 77.2f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                curveToRelative(0f, -16.1f, 13.1f, -29.2f, 29.2f, -29.2f)
                close()
                moveToRelative(28f, 168f)
                curveToRelative(0f, -15.5f, -12.5f, -28f, -28f, -28f)
                reflectiveCurveToRelative(-28f, 12.5f, -28f, 28f)
                reflectiveCurveToRelative(12.5f, 28f, 28f, 28f)
                reflectiveCurveToRelative(28f, -12.5f, 28f, -28f)
                close()
            }
        }.build()
        return _ClipboardQuestion!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardQuestion: ImageVector? = null

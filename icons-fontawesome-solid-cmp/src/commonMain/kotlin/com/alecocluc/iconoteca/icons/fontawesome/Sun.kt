package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Sun: ImageVector
    get() {
        if (_Sun != null) {
            return _Sun!!
        }
        _Sun = ImageVector.Builder(
            name = "Sun",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, -32f)
                curveToRelative(8.4f, 0f, 16.3f, 4.4f, 20.6f, 11.7f)
                lineTo(364.1f, 72.3f)
                lineTo(468.9f, 46f)
                curveToRelative(8.2f, -2f, 16.9f, 0.4f, 22.8f, 6.3f)
                reflectiveCurveTo(500f, 67f, 498f, 75.1f)
                lineToRelative(-26.3f, 104.7f)
                lineToRelative(92.7f, 55.5f)
                curveToRelative(7.2f, 4.3f, 11.7f, 12.2f, 11.7f, 20.6f)
                reflectiveCurveToRelative(-4.4f, 16.3f, -11.7f, 20.6f)
                lineTo(471.7f, 332.1f)
                lineTo(498f, 436.8f)
                curveToRelative(2f, 8.2f, -0.4f, 16.9f, -6.3f, 22.8f)
                reflectiveCurveTo(477f, 468f, 468.9f, 466f)
                lineToRelative(-104.7f, -26.3f)
                lineToRelative(-55.5f, 92.7f)
                curveToRelative(-4.3f, 7.2f, -12.2f, 11.7f, -20.6f, 11.7f)
                reflectiveCurveToRelative(-16.3f, -4.4f, -20.6f, -11.7f)
                lineTo(211.9f, 439.7f)
                lineTo(107.2f, 466f)
                curveToRelative(-8.2f, 2f, -16.8f, -0.4f, -22.8f, -6.3f)
                reflectiveCurveTo(76f, 445f, 78f, 436.8f)
                lineToRelative(26.2f, -104.7f)
                lineToRelative(-92.6f, -55.5f)
                curveTo(4.4f, 272.2f, 0f, 264.4f, 0f, 256f)
                reflectiveCurveToRelative(4.4f, -16.3f, 11.7f, -20.6f)
                lineTo(104.3f, 179.9f)
                lineTo(78f, 75.1f)
                curveToRelative(-2f, -8.2f, 0.3f, -16.8f, 6.3f, -22.8f)
                reflectiveCurveTo(99f, 44f, 107.2f, 46f)
                lineToRelative(104.7f, 26.2f)
                lineToRelative(55.5f, -92.6f)
                lineToRelative(1.8f, -2.6f)
                curveToRelative(4.5f, -5.7f, 11.4f, -9.1f, 18.8f, -9.1f)
                close()
                moveToRelative(0f, 144f)
                arcToRelative(144f, 144f, 0f, true, false, 0f, 288f)
                arcToRelative(144f, 144f, 0f, true, false, 0f, -288f)
                close()
                moveToRelative(0f, 240f)
                arcToRelative(96f, 96f, 0f, true, true, 0f, -192f)
                arcToRelative(96f, 96f, 0f, true, true, 0f, 192f)
                close()
            }
        }.build()
        return _Sun!!
    }

@Suppress("ObjectPropertyName")
private var _Sun: ImageVector? = null

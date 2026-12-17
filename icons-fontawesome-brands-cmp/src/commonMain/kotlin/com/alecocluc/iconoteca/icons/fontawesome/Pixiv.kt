package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Pixiv: ImageVector
    get() {
        if (_Pixiv != null) {
            return _Pixiv!!
        }
        _Pixiv = ImageVector.Builder(
            name = "Pixiv",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 32f)
                curveTo(43f, 32f, 0f, 75f, 0f, 128f)
                lineTo(0f, 384f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                lineToRelative(256f, 0f)
                curveToRelative(53f, 0f, 96f, -43f, 96f, -96f)
                lineToRelative(0f, -256f)
                curveToRelative(0f, -53f, -43f, -96f, -96f, -96f)
                lineTo(96f, 32f)
                close()
                moveToRelative(77.7f, 217.3f)
                arcToRelative(60.1f, 60.1f, 0f, true, false, 120.3f, 0f)
                arcToRelative(60.1f, 60.1f, 0f, true, false, -120.3f, 0f)
                close()
                moveTo(119.1f, 387.8f)
                curveToRelative(-0.3f, -0.8f, -0.5f, -1.7f, -0.5f, -2.6f)
                lineToRelative(0f, -244.3f)
                curveToRelative(0f, -1.8f, 0.7f, -3.6f, 2f, -4.9f)
                reflectiveCurveToRelative(3f, -2f, 4.9f, -2f)
                lineToRelative(16.9f, 0f)
                curveToRelative(1.2f, 0f, 2.3f, 0.3f, 3.3f, 0.8f)
                reflectiveCurveToRelative(1.9f, 1.3f, 2.5f, 2.3f)
                lineToRelative(14f, 21.8f)
                curveToRelative(19.7f, -15.6f, 44.5f, -25f, 71.6f, -25f)
                curveToRelative(63.6f, 0f, 115.2f, 51.6f, 115.2f, 115.2f)
                reflectiveCurveTo(297.5f, 364.5f, 233.8f, 364.5f)
                curveToRelative(-22f, 0f, -42.6f, -6.2f, -60.1f, -16.9f)
                lineToRelative(0f, 37.6f)
                curveToRelative(0f, 0.9f, -0.2f, 1.8f, -0.5f, 2.6f)
                reflectiveCurveToRelative(-0.9f, 1.6f, -1.5f, 2.2f)
                reflectiveCurveToRelative(-1.4f, 1.1f, -2.2f, 1.5f)
                reflectiveCurveToRelative(-1.7f, 0.5f, -2.6f, 0.5f)
                lineToRelative(-41.3f, 0f)
                curveToRelative(-0.9f, 0f, -1.8f, -0.2f, -2.6f, -0.5f)
                reflectiveCurveToRelative(-1.6f, -0.9f, -2.2f, -1.5f)
                reflectiveCurveToRelative(-1.1f, -1.4f, -1.5f, -2.2f)
                close()
            }
        }.build()
        return _Pixiv!!
    }

@Suppress("ObjectPropertyName")
private var _Pixiv: ImageVector? = null

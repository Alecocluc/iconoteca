package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HandPeace: ImageVector
    get() {
        if (_HandPeace != null) {
            return _HandPeace!!
        }
        _HandPeace = ImageVector.Builder(
            name = "HandPeace",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 208f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -208f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
                moveToRelative(96f, 160f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
                moveToRelative(64f, 64f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                reflectiveCurveToRelative(32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -64f)
                close()
                moveTo(61.3f, 51.2f)
                lineTo(143.9f, 240f)
                lineTo(74.1f, 240f)
                lineTo(2.7f, 76.8f)
                curveTo(-4.4f, 60.6f, 3f, 41.8f, 19.2f, 34.7f)
                reflectiveCurveTo(54.2f, 35f, 61.3f, 51.2f)
                close()
                moveToRelative(27f, 221.3f)
                lineToRelative(-0.2f, -0.5f)
                lineToRelative(95.9f, 0f)
                curveToRelative(22.1f, 0f, 40f, 17.9f, 40f, 40f)
                reflectiveCurveToRelative(-17.9f, 40f, -40f, 40f)
                lineToRelative(-56f, 0f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                reflectiveCurveToRelative(7.2f, 16f, 16f, 16f)
                lineToRelative(56f, 0f)
                curveToRelative(39.8f, 0f, 72f, -32.2f, 72f, -72f)
                lineToRelative(0f, -0.6f)
                curveToRelative(9.4f, 5.4f, 20.3f, 8.6f, 32f, 8.6f)
                curveToRelative(13.2f, 0f, 25.4f, -4f, 35.6f, -10.8f)
                curveToRelative(8.7f, 24.9f, 32.5f, 42.8f, 60.4f, 42.8f)
                curveToRelative(11.7f, 0f, 22.6f, -3.1f, 32f, -8.6f)
                lineToRelative(0f, 8.6f)
                curveToRelative(0f, 88.4f, -71.6f, 160f, -160f, 160f)
                lineToRelative(-61.7f, 0f)
                curveToRelative(-42.4f, 0f, -83.1f, -16.9f, -113.1f, -46.9f)
                lineTo(69.5f, 453.5f)
                curveTo(45.5f, 429.5f, 32f, 396.9f, 32f, 363f)
                lineToRelative(0f, -27f)
                curveToRelative(0f, -32.7f, 24.6f, -59.7f, 56.3f, -63.5f)
                close()
            }
        }.build()
        return _HandPeace!!
    }

@Suppress("ObjectPropertyName")
private var _HandPeace: ImageVector? = null

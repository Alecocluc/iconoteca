package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Themeco: ImageVector
    get() {
        if (_Themeco != null) {
            return _Themeco!!
        }
        _Themeco = ImageVector.Builder(
            name = "Themeco",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(202.9f, 8.4f)
                curveToRelative(9.9f, -5.7f, 26f, -5.8f, 36f, -0.2f)
                lineTo(430f, 115.9f)
                curveToRelative(10f, 5.6f, 18f, 19.4f, 18f, 30.9f)
                lineTo(448f, 364f)
                curveToRelative(0f, 11.4f, -8.1f, 25.3f, -18f, 31f)
                lineTo(238.8f, 503.7f)
                curveToRelative(-9.9f, 5.7f, -26f, 5.6f, -35.8f, -0.2f)
                lineTo(17.9f, 395.1f)
                curveTo(8f, 389.3f, 0f, 375.4f, 0f, 364f)
                lineTo(0f, 146.7f)
                curveToRelative(0f, -11.4f, 8f, -25.4f, 17.9f, -31.1f)
                lineTo(202.9f, 8.4f)
                close()
                moveTo(125.5f, 208.3f)
                curveToRelative(-15.9f, 0f, -31.9f, 0.1f, -47.8f, 0.1f)
                lineToRelative(0f, 101.4f)
                lineToRelative(19.1f, 0f)
                lineToRelative(0f, -29.8f)
                lineToRelative(28.7f, 0f)
                curveToRelative(49.7f, 0f, 49.6f, -71.7f, 0f, -71.7f)
                close()
                moveTo(265.6f, 308.6f)
                lineToRelative(-30.7f, -34.6f)
                curveToRelative(37f, -7.5f, 34.8f, -65.2f, -10.9f, -65.5f)
                curveToRelative(-16.1f, 0f, -32.2f, -0.1f, -48.3f, -0.1f)
                lineToRelative(0f, 101.6f)
                lineToRelative(19.1f, 0f)
                lineToRelative(0f, -33.9f)
                lineToRelative(18.4f, 0f)
                lineToRelative(29.6f, 33.9f)
                lineToRelative(22.8f, 0f)
                lineToRelative(0f, -1.3f)
                close()
                moveToRelative(-41.6f, -82.3f)
                curveToRelative(23.3f, 0f, 23.3f, 32.5f, 0f, 32.5f)
                lineToRelative(-29.1f, 0f)
                lineToRelative(0f, -32.5f)
                lineToRelative(29.1f, 0f)
                close()
                moveToRelative(-95.6f, -1.6f)
                curveToRelative(21.2f, 0f, 21.1f, 38.9f, 0f, 38.9f)
                lineToRelative(-32.3f, 0f)
                lineToRelative(0f, -38.8f)
                lineToRelative(32.3f, 0f)
                close()
                moveToRelative(192.6f, -18.2f)
                curveToRelative(-68.5f, 0f, -71f, 105.8f, 0f, 105.8f)
                curveToRelative(69.5f, 0f, 69.4f, -105.8f, 0f, -105.8f)
                close()
                moveToRelative(0f, 17.4f)
                curveToRelative(44.1f, 0f, 44.8f, 70.9f, 0f, 70.9f)
                reflectiveCurveToRelative(-44.4f, -70.9f, 0f, -70.9f)
                close()
            }
        }.build()
        return _Themeco!!
    }

@Suppress("ObjectPropertyName")
private var _Themeco: ImageVector? = null

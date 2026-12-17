package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Instagram: ImageVector
    get() {
        if (_Instagram != null) {
            return _Instagram!!
        }
        _Instagram = ImageVector.Builder(
            name = "Instagram",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224.3f, 141f)
                arcToRelative(115f, 115f, 0f, true, false, -0.6f, 230f)
                arcToRelative(115f, 115f, 0f, true, false, 0.6f, -230f)
                close()
                moveToRelative(-0.6f, 40.4f)
                arcToRelative(74.6f, 74.6f, 0f, true, true, 0.6f, 149.2f)
                arcToRelative(74.6f, 74.6f, 0f, true, true, -0.6f, -149.2f)
                close()
                moveToRelative(93.4f, -45.1f)
                arcToRelative(26.8f, 26.8f, 0f, true, true, 53.6f, 0f)
                arcToRelative(26.8f, 26.8f, 0f, true, true, -53.6f, 0f)
                close()
                moveToRelative(129.7f, 27.2f)
                curveToRelative(-1.7f, -35.9f, -9.9f, -67.7f, -36.2f, -93.9f)
                curveToRelative(-26.2f, -26.2f, -58f, -34.4f, -93.9f, -36.2f)
                curveToRelative(-37f, -2.1f, -147.9f, -2.1f, -184.9f, 0f)
                curveToRelative(-35.8f, 1.7f, -67.6f, 9.9f, -93.9f, 36.1f)
                reflectiveCurveToRelative(-34.4f, 58f, -36.2f, 93.9f)
                curveToRelative(-2.1f, 37f, -2.1f, 147.9f, 0f, 184.9f)
                curveToRelative(1.7f, 35.9f, 9.9f, 67.7f, 36.2f, 93.9f)
                reflectiveCurveToRelative(58f, 34.4f, 93.9f, 36.2f)
                curveToRelative(37f, 2.1f, 147.9f, 2.1f, 184.9f, 0f)
                curveToRelative(35.9f, -1.7f, 67.7f, -9.9f, 93.9f, -36.2f)
                curveToRelative(26.2f, -26.2f, 34.4f, -58f, 36.2f, -93.9f)
                curveToRelative(2.1f, -37f, 2.1f, -147.8f, 0f, -184.8f)
                close()
                moveTo(399f, 388f)
                curveToRelative(-7.8f, 19.6f, -22.9f, 34.7f, -42.6f, 42.6f)
                curveToRelative(-29.5f, 11.7f, -99.5f, 9f, -132.1f, 9f)
                reflectiveCurveToRelative(-102.7f, 2.6f, -132.1f, -9f)
                curveToRelative(-19.6f, -7.8f, -34.7f, -22.9f, -42.6f, -42.6f)
                curveToRelative(-11.7f, -29.5f, -9f, -99.5f, -9f, -132.1f)
                reflectiveCurveToRelative(-2.6f, -102.7f, 9f, -132.1f)
                curveToRelative(7.8f, -19.6f, 22.9f, -34.7f, 42.6f, -42.6f)
                curveToRelative(29.5f, -11.7f, 99.5f, -9f, 132.1f, -9f)
                reflectiveCurveToRelative(102.7f, -2.6f, 132.1f, 9f)
                curveToRelative(19.6f, 7.8f, 34.7f, 22.9f, 42.6f, 42.6f)
                curveToRelative(11.7f, 29.5f, 9f, 99.5f, 9f, 132.1f)
                reflectiveCurveToRelative(2.7f, 102.7f, -9f, 132.1f)
                close()
            }
        }.build()
        return _Instagram!!
    }

@Suppress("ObjectPropertyName")
private var _Instagram: ImageVector? = null

package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Etsy: ImageVector
    get() {
        if (_Etsy != null) {
            return _Etsy!!
        }
        _Etsy = ImageVector.Builder(
            name = "Etsy",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(384f, 348f)
                curveToRelative(-1.8f, 10.7f, -13.8f, 110f, -15.5f, 132f)
                curveToRelative(-117.9f, -4.3f, -219.9f, -4.7f, -368.5f, 0f)
                lineToRelative(0f, -25.5f)
                curveToRelative(45.5f, -8.9f, 60.6f, -8f, 61f, -35.2f)
                curveToRelative(1.8f, -72.3f, 3.5f, -244.1f, 0f, -322f)
                curveToRelative(-1f, -28.5f, -12.1f, -26.8f, -61f, -36f)
                lineTo(0f, 35.8f)
                curveToRelative(73.9f, 2.4f, 255.9f, 8.6f, 363f, -3.8f)
                curveToRelative(-3.5f, 38.2f, -7.8f, 126.5f, -7.8f, 126.5f)
                lineToRelative(-23.2f, 0f)
                curveTo(320.9f, 115.7f, 313.2f, 68f, 277.3f, 68f)
                lineToRelative(-137f, 0f)
                curveToRelative(-10.2f, 0f, -10.7f, 3.5f, -10.7f, 9.8f)
                lineToRelative(0f, 163.8f)
                curveToRelative(58f, 0.5f, 88.5f, -2.5f, 88.5f, -2.5f)
                curveToRelative(29.8f, -1f, 27.6f, -8.5f, 40.7f, -65.3f)
                lineToRelative(25.8f, 0f)
                curveToRelative(-4.4f, 101.4f, -3.9f, 61.8f, -1.8f, 160.3f)
                lineTo(257f, 334f)
                curveToRelative(-9.2f, -40.1f, -9.1f, -61f, -39.5f, -61.5f)
                curveToRelative(0f, 0f, -21.5f, -2f, -88f, -2f)
                lineToRelative(0f, 139f)
                curveToRelative(0f, 26f, 14.3f, 38.3f, 44.3f, 38.3f)
                lineToRelative(89.3f, 0f)
                curveToRelative(63.6f, 0f, 66.6f, -25f, 98.7f, -99.8f)
                lineToRelative(22.2f, 0f)
                close()
            }
        }.build()
        return _Etsy!!
    }

@Suppress("ObjectPropertyName")
private var _Etsy: ImageVector? = null

package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Xing: ImageVector
    get() {
        if (_Xing != null) {
            return _Xing!!
        }
        _Xing = ImageVector.Builder(
            name = "Xing",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(162.7f, 210f)
                curveToRelative(-1.8f, 3.3f, -25.2f, 44.4f, -70.1f, 123.5f)
                curveToRelative(-4.9f, 8.3f, -10.8f, 12.5f, -17.7f, 12.5f)
                lineTo(9.8f, 346f)
                curveToRelative(-7.7f, 0f, -12.1f, -7.5f, -8.5f, -14.4f)
                lineToRelative(69f, -121.3f)
                curveToRelative(0.2f, 0f, 0.2f, -0.1f, 0f, -0.3f)
                lineTo(26.4f, 134.4f)
                curveToRelative(-4.3f, -7.8f, 0.3f, -14.1f, 8.5f, -14.1f)
                lineToRelative(65.1f, 0f)
                curveToRelative(7.3f, 0f, 13.3f, 4.1f, 18f, 12.2f)
                lineTo(162.7f, 210f)
                close()
                moveTo(382.6f, 46.1f)
                lineToRelative(-144f, 253f)
                lineToRelative(0f, 0.3f)
                lineToRelative(91.6f, 166.6f)
                curveToRelative(3.9f, 7.1f, 0.2f, 14.1f, -8.5f, 14.1f)
                lineToRelative(-65.2f, 0f)
                curveToRelative(-7.6f, 0f, -13.6f, -4f, -18f, -12.2f)
                lineTo(146.1f, 299.4f)
                curveToRelative(3.3f, -5.8f, 51.5f, -90.8f, 144.8f, -255.2f)
                curveToRelative(4.6f, -8.1f, 10.4f, -12.2f, 17.5f, -12.2f)
                lineToRelative(65.7f, 0f)
                curveToRelative(8f, 0f, 12.3f, 6.7f, 8.5f, 14.1f)
                close()
            }
        }.build()
        return _Xing!!
    }

@Suppress("ObjectPropertyName")
private var _Xing: ImageVector? = null

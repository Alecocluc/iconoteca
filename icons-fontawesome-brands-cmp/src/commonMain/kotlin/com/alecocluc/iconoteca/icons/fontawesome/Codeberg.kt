package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Brands.Codeberg: ImageVector
    get() {
        if (_Codeberg != null) {
            return _Codeberg!!
        }
        _Codeberg = ImageVector.Builder(
            name = "Codeberg",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 256f)
                curveToRelative(0f, 48.1f, 13.5f, 95.3f, 39.1f, 136f)
                lineTo(252.5f, 116.1f)
                curveToRelative(1.5f, -2f, 5.4f, -2f, 6.9f, 0f)
                lineToRelative(89.1f, 115.2f)
                lineToRelative(-63.8f, 0f)
                lineToRelative(1.4f, 5.1f)
                lineToRelative(66.4f, 0f)
                lineToRelative(18.8f, 24.3f)
                lineToRelative(-78.4f, 0f)
                lineToRelative(2.2f, 8f)
                lineToRelative(82.4f, 0f)
                lineToRelative(16.6f, 21.4f)
                lineToRelative(-93f, 0f)
                lineToRelative(2.9f, 10.3f)
                lineToRelative(98f, 0f)
                lineToRelative(14.8f, 19.1f)
                lineToRelative(-107.5f, 0f)
                lineToRelative(3.5f, 12.6f)
                lineToRelative(113.6f, 0f)
                lineToRelative(13f, 16.8f)
                lineToRelative(-122f, 0f)
                lineToRelative(3.9f, 13.9f)
                lineToRelative(128.8f, 0f)
                lineToRelative(12f, 15.5f)
                lineToRelative(-136.5f, 0f)
                lineToRelative(3.9f, 13.9f)
                lineToRelative(143.3f, 0f)
                curveTo(498.5f, 351.2f, 512f, 304f, 512f, 256f)
                curveTo(512f, 114.6f, 397.4f, 0f, 256f, 0f)
                reflectiveCurveTo(0f, 114.6f, 0f, 256f)
                close()
                moveTo(333.9f, 407.5f)
                lineToRelative(3.9f, 13.9f)
                lineToRelative(113.6f, 0f)
                curveToRelative(3.7f, -4.4f, 7.5f, -9.2f, 11f, -13.9f)
                lineToRelative(-128.5f, 0f)
                close()
                moveToRelative(8.2f, 29.4f)
                lineToRelative(3.8f, 13.9f)
                lineToRelative(76f, 0f)
                curveToRelative(5f, -4.2f, 10.4f, -9.1f, 15.2f, -13.9f)
                lineToRelative(-95f, 0f)
                close()
                moveToRelative(8.2f, 29.4f)
                lineToRelative(3.9f, 13.8f)
                lineToRelative(25.7f, 0f)
                curveToRelative(7.6f, -4.4f, 14.6f, -8.8f, 22.2f, -13.8f)
                lineToRelative(-51.8f, 0f)
                close()
            }
        }.build()
        return _Codeberg!!
    }

@Suppress("ObjectPropertyName")
private var _Codeberg: ImageVector? = null

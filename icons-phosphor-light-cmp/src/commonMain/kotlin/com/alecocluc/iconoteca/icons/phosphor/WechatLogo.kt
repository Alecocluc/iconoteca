package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.WechatLogo: ImageVector
    get() {
        if (_WechatLogo != null) {
            return _WechatLogo!!
        }
        _WechatLogo = ImageVector.Builder(
            name = "WechatLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.66f, 187.13f)
                arcToRelative(78f, 78f, 0f, false, false, -61.47f, -112.7f)
                arcToRelative(78f, 78f, 0f, true, false, -141.85f, 64.7f)
                lineTo(18.47f, 166.7f)
                arcTo(12f, 12f, 0f, false, false, 33.3f, 181.53f)
                lineToRelative(27.56f, -7.87f)
                arcToRelative(77.06f, 77.06f, 0f, false, false, 27f, 7.92f)
                arcToRelative(78f, 78f, 0f, false, false, 107.29f, 40.08f)
                lineToRelative(27.57f, 7.87f)
                arcToRelative(12f, 12f, 0f, false, false, 14.83f, -14.83f)
                close()
                moveTo(64.41f, 162f)
                arcToRelative(6f, 6f, 0f, false, false, -4.53f, -0.5f)
                lineTo(30f, 170f)
                lineToRelative(8.53f, -29.87f)
                arcToRelative(6f, 6f, 0f, false, false, -0.5f, -4.53f)
                arcToRelative(66f, 66f, 0f, true, true, 116.85f, -61.4f)
                arcToRelative(77.92f, 77.92f, 0f, false, false, -71f, 94.68f)
                arcTo(64.87f, 64.87f, 0f, false, true, 64.41f, 162f)
                close()
                moveToRelative(153.05f, 26.16f)
                lineTo(226f, 218f)
                lineToRelative(-29.87f, -8.53f)
                arcToRelative(6f, 6f, 0f, false, false, -4.53f, 0.5f)
                arcTo(66f, 66f, 0f, true, true, 218f, 183.59f)
                arcTo(6f, 6f, 0f, false, false, 217.46f, 188.12f)
                close()
                moveTo(142f, 140f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 142f, 140f)
                close()
                moveToRelative(56f, 0f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 198f, 140f)
                close()
            }
        }.build()
        return _WechatLogo!!
    }

@Suppress("ObjectPropertyName")
private var _WechatLogo: ImageVector? = null

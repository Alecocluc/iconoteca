package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.WechatLogo: ImageVector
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
                moveTo(235.6f, 215.24f)
                lineToRelative(-8.09f, -28.32f)
                arcToRelative(76f, 76f, 0f, false, false, -60.72f, -110.6f)
                arcToRelative(76f, 76f, 0f, true, false, -138.3f, 62.6f)
                lineTo(20.4f, 167.24f)
                arcTo(10f, 10f, 0f, false, false, 30f, 180f)
                arcToRelative(10.08f, 10.08f, 0f, false, false, 2.8f, -0.4f)
                lineToRelative(28.32f, -8.09f)
                arcToRelative(75.07f, 75.07f, 0f, false, false, 28.16f, 8.17f)
                arcToRelative(76f, 76f, 0f, false, false, 105.68f, 39.83f)
                lineToRelative(28.32f, 8.09f)
                arcToRelative(10.08f, 10.08f, 0f, false, false, 2.8f, 0.4f)
                arcToRelative(10f, 10f, 0f, false, false, 9.56f, -12.76f)
                close()
                moveTo(63.45f, 163.71f)
                arcToRelative(4f, 4f, 0f, false, false, -3f, -0.33f)
                lineToRelative(-29.87f, 8.53f)
                arcToRelative(2f, 2f, 0f, false, true, -2.47f, -2.47f)
                lineToRelative(8.53f, -29.87f)
                arcToRelative(4f, 4f, 0f, false, false, -0.33f, -3f)
                arcTo(68f, 68f, 0f, true, true, 158f, 76.05f)
                arcToRelative(76f, 76f, 0f, false, false, -71.5f, 95.27f)
                arcTo(67.12f, 67.12f, 0f, false, true, 63.45f, 163.71f)
                close()
                moveToRelative(164f, 55.69f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 0.51f)
                lineToRelative(-29.87f, -8.53f)
                arcToRelative(4f, 4f, 0f, false, false, -3f, 0.33f)
                arcToRelative(68f, 68f, 0f, true, true, 27.16f, -27.16f)
                arcToRelative(4f, 4f, 0f, false, false, -0.33f, 3f)
                lineToRelative(8.53f, 29.87f)
                arcTo(2f, 2f, 0f, false, true, 227.4f, 219.4f)
                close()
                moveTo(140f, 140f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 140f, 140f)
                close()
                moveToRelative(56f, 0f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 196f, 140f)
                close()
            }
        }.build()
        return _WechatLogo!!
    }

@Suppress("ObjectPropertyName")
private var _WechatLogo: ImageVector? = null

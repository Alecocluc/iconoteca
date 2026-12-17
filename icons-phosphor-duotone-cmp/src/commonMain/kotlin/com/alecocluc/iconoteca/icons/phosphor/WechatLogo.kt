package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.WechatLogo: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(231.76f, 216.34f)
                arcToRelative(6f, 6f, 0f, false, true, -7.42f, 7.42f)
                lineToRelative(-29.87f, -8.53f)
                arcToRelative(72f, 72f, 0f, true, true, 28.76f, -28.76f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(231.79f, 187.33f)
                arcTo(80f, 80f, 0f, false, false, 169.58f, 72.59f)
                arcTo(80f, 80f, 0f, true, false, 24.21f, 139.33f)
                lineToRelative(-7.66f, 26.82f)
                arcTo(14f, 14f, 0f, false, false, 30f, 184f)
                arcToRelative(13.65f, 13.65f, 0f, false, false, 3.84f, -0.54f)
                lineToRelative(26.82f, -7.66f)
                arcToRelative(78.86f, 78.86f, 0f, false, false, 25.77f, 7.63f)
                arcToRelative(80f, 80f, 0f, false, false, 108.89f, 40.37f)
                lineToRelative(26.82f, 7.66f)
                arcToRelative(14f, 14f, 0f, false, false, 17.3f, -17.3f)
                close()
                moveTo(65.36f, 160.21f)
                arcToRelative(8f, 8f, 0f, false, false, -6f, -0.68f)
                lineToRelative(-26.41f, 7.55f)
                lineToRelative(7.55f, -26.41f)
                arcToRelative(8f, 8f, 0f, false, false, -0.68f, -6f)
                arcTo(64f, 64f, 0f, false, true, 151.68f, 72.43f)
                arcTo(80.12f, 80.12f, 0f, false, false, 80f, 152f)
                arcToRelative(79.31f, 79.31f, 0f, false, false, 1.31f, 14.3f)
                arcTo(63.34f, 63.34f, 0f, false, true, 65.36f, 160.21f)
                close()
                moveToRelative(150.17f, 28.46f)
                lineToRelative(7.55f, 26.41f)
                lineToRelative(-26.41f, -7.55f)
                arcToRelative(8f, 8f, 0f, false, false, -6f, 0.68f)
                arcToRelative(63.95f, 63.95f, 0f, true, true, 25.57f, -25.57f)
                arcTo(8f, 8f, 0f, false, false, 215.53f, 188.67f)
                close()
                moveTo(144f, 140f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 144f, 140f)
                close()
                moveToRelative(56f, 0f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 200f, 140f)
                close()
            }
        }.build()
        return _WechatLogo!!
    }

@Suppress("ObjectPropertyName")
private var _WechatLogo: ImageVector? = null

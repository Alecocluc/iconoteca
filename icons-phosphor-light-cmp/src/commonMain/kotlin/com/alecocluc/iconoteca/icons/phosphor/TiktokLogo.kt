package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.TiktokLogo: ImageVector
    get() {
        if (_TiktokLogo != null) {
            return _TiktokLogo!!
        }
        _TiktokLogo = ImageVector.Builder(
            name = "TiktokLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 74f)
                arcToRelative(50.06f, 50.06f, 0f, false, true, -50f, -50f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineTo(128f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(156f)
                arcToRelative(22f, 22f, 0f, true, true, -31.43f, -19.89f)
                arcTo(6f, 6f, 0f, false, false, 94f, 130.69f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, -7f, -5.91f)
                curveTo(52.2f, 88.28f, 26f, 120.05f, 26f, 156f)
                arcToRelative(74f, 74f, 0f, false, false, 148f, 0f)
                verticalLineTo(112.93f)
                arcTo(101.28f, 101.28f, 0f, false, false, 224f, 126f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(80f)
                arcTo(6f, 6f, 0f, false, false, 224f, 74f)
                close()
                moveToRelative(-6f, 39.8f)
                arcToRelative(89.13f, 89.13f, 0f, false, true, -46.5f, -16.69f)
                arcTo(6f, 6f, 0f, false, false, 162f, 102f)
                verticalLineToRelative(54f)
                arcToRelative(62f, 62f, 0f, false, true, -124f, 0f)
                curveToRelative(0f, -27.72f, 18.47f, -52.48f, 44f, -60.38f)
                verticalLineToRelative(31.53f)
                arcTo(34f, 34f, 0f, true, false, 134f, 156f)
                verticalLineTo(30f)
                horizontalLineToRelative(28.29f)
                arcTo(62.09f, 62.09f, 0f, false, false, 218f, 85.71f)
                close()
            }
        }.build()
        return _TiktokLogo!!
    }

@Suppress("ObjectPropertyName")
private var _TiktokLogo: ImageVector? = null

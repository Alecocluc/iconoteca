package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TiktokLogo: ImageVector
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
                moveTo(224f, 76f)
                arcToRelative(52.06f, 52.06f, 0f, false, true, -52f, -52f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(128f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(156f)
                arcToRelative(24f, 24f, 0f, true, true, -34.28f, -21.69f)
                arcTo(4f, 4f, 0f, false, false, 92f, 130.69f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, -4.7f, -3.94f)
                curveTo(53.49f, 90.08f, 28f, 121f, 28f, 156f)
                arcToRelative(72f, 72f, 0f, false, false, 144f, 0f)
                verticalLineTo(109.44f)
                arcTo(99.26f, 99.26f, 0f, false, false, 224f, 124f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(80f)
                arcTo(4f, 4f, 0f, false, false, 224f, 76f)
                close()
                moveToRelative(-4f, 39.92f)
                arcToRelative(91.32f, 91.32f, 0f, false, true, -49.66f, -17.18f)
                arcTo(4f, 4f, 0f, false, false, 164f, 102f)
                verticalLineToRelative(54f)
                arcToRelative(64f, 64f, 0f, false, true, -128f, 0f)
                curveToRelative(0f, -29.52f, 20.32f, -55.79f, 48f, -63f)
                verticalLineToRelative(35.31f)
                arcTo(32f, 32f, 0f, true, false, 132f, 156f)
                verticalLineTo(28f)
                horizontalLineToRelative(32.13f)
                arcTo(60.11f, 60.11f, 0f, false, false, 220f, 83.87f)
                close()
            }
        }.build()
        return _TiktokLogo!!
    }

@Suppress("ObjectPropertyName")
private var _TiktokLogo: ImageVector? = null

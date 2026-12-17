package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Gif: ImageVector
    get() {
        if (_Gif != null) {
            return _Gif!!
        }
        _Gif = ImageVector.Builder(
            name = "Gif",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(142f, 72f)
                verticalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(82f, -6f)
                horizontalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(134f)
                horizontalLineToRelative(34f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(182f)
                verticalLineTo(78f)
                horizontalLineToRelative(42f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(96f, 122f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(90f)
                verticalLineToRelative(18f)
                arcToRelative(26f, 26f, 0f, false, true, -52f, 0f)
                verticalLineTo(104f)
                arcTo(26f, 26f, 0f, false, true, 64f, 78f)
                curveToRelative(12.07f, 0f, 23.33f, 8.38f, 26.19f, 19.5f)
                arcToRelative(6f, 6f, 0f, true, false, 11.62f, -3f)
                curveTo(97.56f, 78f, 81.66f, 66f, 64f, 66f)
                arcToRelative(38f, 38f, 0f, false, false, -38f, 38f)
                verticalLineToRelative(48f)
                arcToRelative(38f, 38f, 0f, false, false, 76f, 0f)
                verticalLineTo(128f)
                arcTo(6f, 6f, 0f, false, false, 96f, 122f)
                close()
            }
        }.build()
        return _Gif!!
    }

@Suppress("ObjectPropertyName")
private var _Gif: ImageVector? = null

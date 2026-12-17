package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Gif: ImageVector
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
                moveTo(140f, 72f)
                verticalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(84f, -4f)
                horizontalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(132f)
                horizontalLineToRelative(36f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(180f)
                verticalLineTo(76f)
                horizontalLineToRelative(44f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(96f, 124f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(92f)
                verticalLineToRelative(20f)
                arcToRelative(28f, 28f, 0f, false, true, -56f, 0f)
                verticalLineTo(104f)
                arcTo(28f, 28f, 0f, false, true, 64f, 76f)
                curveToRelative(13f, 0f, 25f, 9f, 28.13f, 21f)
                arcToRelative(4f, 4f, 0f, true, false, 7.74f, -2f)
                curveTo(95.85f, 79.36f, 80.76f, 68f, 64f, 68f)
                arcToRelative(36f, 36f, 0f, false, false, -36f, 36f)
                verticalLineToRelative(48f)
                arcToRelative(36f, 36f, 0f, false, false, 72f, 0f)
                verticalLineTo(128f)
                arcTo(4f, 4f, 0f, false, false, 96f, 124f)
                close()
            }
        }.build()
        return _Gif!!
    }

@Suppress("ObjectPropertyName")
private var _Gif: ImageVector? = null

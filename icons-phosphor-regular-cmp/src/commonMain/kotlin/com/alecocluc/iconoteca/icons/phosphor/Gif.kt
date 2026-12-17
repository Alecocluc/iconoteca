package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Gif: ImageVector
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
                moveTo(144f, 72f)
                verticalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(80f, -8f)
                horizontalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(136f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(184f)
                verticalLineTo(80f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(96f, 120f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(88f)
                verticalLineToRelative(16f)
                arcToRelative(24f, 24f, 0f, false, true, -48f, 0f)
                verticalLineTo(104f)
                arcTo(24f, 24f, 0f, false, true, 64f, 80f)
                curveToRelative(11.19f, 0f, 21.61f, 7.74f, 24.25f, 18f)
                arcToRelative(8f, 8f, 0f, false, false, 15.5f, -4f)
                curveTo(99.27f, 76.62f, 82.56f, 64f, 64f, 64f)
                arcToRelative(40f, 40f, 0f, false, false, -40f, 40f)
                verticalLineToRelative(48f)
                arcToRelative(40f, 40f, 0f, false, false, 80f, 0f)
                verticalLineTo(128f)
                arcTo(8f, 8f, 0f, false, false, 96f, 120f)
                close()
            }
        }.build()
        return _Gif!!
    }

@Suppress("ObjectPropertyName")
private var _Gif: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Gif: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 56f)
                verticalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 40f, 40f)
                horizontalLineTo(216f)
                arcTo(16f, 16f, 0f, false, true, 232f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 88f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(176f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(176f)
                verticalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(32f)
                arcTo(8f, 8f, 0f, false, true, 208f, 88f)
                close()
                moveToRelative(-72f, -8f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 136f, 80f)
                close()
                moveToRelative(-32f, 40f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(8f)
                arcToRelative(16f, 16f, 0f, false, true, -32f, 0f)
                verticalLineTo(112f)
                arcToRelative(16f, 16f, 0f, false, true, 27.93f, -10.67f)
                arcToRelative(8f, 8f, 0f, true, false, 11.92f, -10.66f)
                arcTo(32f, 32f, 0f, false, false, 48f, 112f)
                verticalLineToRelative(32f)
                arcToRelative(32f, 32f, 0f, false, false, 64f, 0f)
                verticalLineTo(128f)
                arcTo(8f, 8f, 0f, false, false, 104f, 120f)
                close()
            }
        }.build()
        return _Gif!!
    }

@Suppress("ObjectPropertyName")
private var _Gif: ImageVector? = null

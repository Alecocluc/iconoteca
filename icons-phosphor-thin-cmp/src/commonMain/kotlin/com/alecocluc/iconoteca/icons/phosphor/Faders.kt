package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Faders: ImageVector
    get() {
        if (_Faders != null) {
            return _Faders!!
        }
        _Faders = ImageVector.Builder(
            name = "Faders",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(132f, 120f)
                verticalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(120f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(68f, 76f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(16f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(200f)
                arcTo(4f, 4f, 0f, false, false, 200f, 196f)
                close()
                moveToRelative(24f, -32f)
                horizontalLineTo(204f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(164f)
                horizontalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(56f, 164f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(168f)
                arcTo(4f, 4f, 0f, false, false, 56f, 164f)
                close()
                moveToRelative(24f, -32f)
                horizontalLineTo(60f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(92f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(72f, -48f)
                horizontalLineTo(132f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(84f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
        }.build()
        return _Faders!!
    }

@Suppress("ObjectPropertyName")
private var _Faders: ImageVector? = null

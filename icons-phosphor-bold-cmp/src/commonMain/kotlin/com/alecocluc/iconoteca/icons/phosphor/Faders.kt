package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Faders: ImageVector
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
                moveTo(140f, 124f)
                verticalLineToRelative(92f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(124f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveToRelative(60f, 68f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(204f)
                arcTo(12f, 12f, 0f, false, false, 200f, 192f)
                close()
                moveToRelative(24f, -40f)
                horizontalLineTo(212f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(152f)
                horizontalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(56f, 160f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(44f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(172f)
                arcTo(12f, 12f, 0f, false, false, 56f, 160f)
                close()
                moveToRelative(24f, -40f)
                horizontalLineTo(68f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(80f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(72f, -48f)
                horizontalLineTo(140f)
                verticalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(72f)
                horizontalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
            }
        }.build()
        return _Faders!!
    }

@Suppress("ObjectPropertyName")
private var _Faders: ImageVector? = null

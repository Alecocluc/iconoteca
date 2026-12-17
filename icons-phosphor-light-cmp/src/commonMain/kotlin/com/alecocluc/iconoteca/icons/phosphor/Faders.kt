package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Faders: ImageVector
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
                moveTo(134f, 120f)
                verticalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(120f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(66f, 74f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(200f)
                arcTo(6f, 6f, 0f, false, false, 200f, 194f)
                close()
                moveToRelative(24f, -32f)
                horizontalLineTo(206f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(162f)
                horizontalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(56f, 162f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(168f)
                arcTo(6f, 6f, 0f, false, false, 56f, 162f)
                close()
                moveToRelative(24f, -32f)
                horizontalLineTo(62f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(90f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(72f, -48f)
                horizontalLineTo(134f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(82f)
                horizontalLineTo(104f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(48f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
            }
        }.build()
        return _Faders!!
    }

@Suppress("ObjectPropertyName")
private var _Faders: ImageVector? = null

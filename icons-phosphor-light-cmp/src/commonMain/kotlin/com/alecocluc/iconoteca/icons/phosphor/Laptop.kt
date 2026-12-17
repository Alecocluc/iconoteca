package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Laptop: ImageVector
    get() {
        if (_Laptop != null) {
            return _Laptop!!
        }
        _Laptop = ImageVector.Builder(
            name = "Laptop",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 170f)
                horizontalLineTo(222f)
                verticalLineTo(72f)
                arcToRelative(22f, 22f, 0f, false, false, -22f, -22f)
                horizontalLineTo(56f)
                arcTo(22f, 22f, 0f, false, false, 34f, 72f)
                verticalLineToRelative(98f)
                horizontalLineTo(24f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(16f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, 22f)
                horizontalLineTo(216f)
                arcToRelative(22f, 22f, 0f, false, false, 22f, -22f)
                verticalLineTo(176f)
                arcTo(6f, 6f, 0f, false, false, 232f, 170f)
                close()
                moveTo(46f, 72f)
                arcTo(10f, 10f, 0f, false, true, 56f, 62f)
                horizontalLineTo(200f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                verticalLineToRelative(98f)
                horizontalLineTo(46f)
                close()
                moveTo(226f, 192f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, 10f)
                horizontalLineTo(40f)
                arcToRelative(10f, 10f, 0f, false, true, -10f, -10f)
                verticalLineTo(182f)
                horizontalLineTo(226f)
                close()
                moveTo(150f, 88f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(32f)
                arcTo(6f, 6f, 0f, false, true, 150f, 88f)
                close()
            }
        }.build()
        return _Laptop!!
    }

@Suppress("ObjectPropertyName")
private var _Laptop: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Newspaper: ImageVector
    get() {
        if (_Newspaper != null) {
            return _Newspaper!!
        }
        _Newspaper = ImageVector.Builder(
            name = "Newspaper",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(182f, 112f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(80f)
                arcTo(6f, 6f, 0f, false, true, 182f, 112f)
                close()
                moveToRelative(-6f, 26f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(54f, -74f)
                verticalLineTo(184f)
                arcToRelative(22f, 22f, 0f, false, true, -22f, 22f)
                horizontalLineTo(32f)
                arcToRelative(22f, 22f, 0f, false, true, -22f, -21.91f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(96f)
                arcToRelative(10f, 10f, 0f, false, false, 20f, 0f)
                verticalLineTo(64f)
                arcTo(14f, 14f, 0f, false, true, 56f, 50f)
                horizontalLineTo(216f)
                arcTo(14f, 14f, 0f, false, true, 230f, 64f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(184f)
                arcToRelative(21.84f, 21.84f, 0f, false, true, -2.41f, 10f)
                horizontalLineTo(208f)
                arcToRelative(10f, 10f, 0f, false, false, 10f, -10f)
                close()
            }
        }.build()
        return _Newspaper!!
    }

@Suppress("ObjectPropertyName")
private var _Newspaper: ImageVector? = null

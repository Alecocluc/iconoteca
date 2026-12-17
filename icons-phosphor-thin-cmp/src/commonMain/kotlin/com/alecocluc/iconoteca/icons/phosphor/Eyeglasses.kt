package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Eyeglasses: ImageVector
    get() {
        if (_Eyeglasses != null) {
            return _Eyeglasses!!
        }
        _Eyeglasses = ImageVector.Builder(
            name = "Eyeglasses",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 44f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                verticalLineToRelative(68f)
                arcToRelative(40f, 40f, 0f, false, false, -71.2f, 16f)
                horizontalLineTo(107.2f)
                arcTo(40f, 40f, 0f, false, false, 36f, 140f)
                verticalLineTo(72f)
                arcTo(20f, 20f, 0f, false, true, 56f, 52f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                arcTo(28f, 28f, 0f, false, false, 28f, 72f)
                verticalLineToRelative(92f)
                arcToRelative(40f, 40f, 0f, false, false, 80f, 0f)
                horizontalLineToRelative(40f)
                arcToRelative(40f, 40f, 0f, false, false, 80f, 0f)
                verticalLineTo(72f)
                arcTo(28f, 28f, 0f, false, false, 200f, 44f)
                close()
                moveTo(68f, 196f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 68f, 196f)
                close()
                moveToRelative(120f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 188f, 196f)
                close()
            }
        }.build()
        return _Eyeglasses!!
    }

@Suppress("ObjectPropertyName")
private var _Eyeglasses: ImageVector? = null

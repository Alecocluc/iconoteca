package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Eyeglasses: ImageVector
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
                moveTo(200f, 42f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                arcToRelative(18f, 18f, 0f, false, true, 18f, 18f)
                verticalLineToRelative(62.65f)
                arcTo(42f, 42f, 0f, false, false, 147.21f, 154f)
                horizontalLineTo(108.79f)
                arcTo(42f, 42f, 0f, false, false, 38f, 134.65f)
                verticalLineTo(72f)
                arcTo(18f, 18f, 0f, false, true, 56f, 54f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                arcTo(30f, 30f, 0f, false, false, 26f, 72f)
                verticalLineToRelative(92f)
                arcToRelative(42f, 42f, 0f, false, false, 84f, 2f)
                horizontalLineToRelative(36.1f)
                arcTo(42f, 42f, 0f, false, false, 230f, 164f)
                verticalLineTo(72f)
                arcTo(30f, 30f, 0f, false, false, 200f, 42f)
                close()
                moveTo(68f, 194f)
                arcToRelative(30f, 30f, 0f, true, true, 30f, -30f)
                arcTo(30f, 30f, 0f, false, true, 68f, 194f)
                close()
                moveToRelative(120f, 0f)
                arcToRelative(30f, 30f, 0f, true, true, 30f, -30f)
                arcTo(30f, 30f, 0f, false, true, 188f, 194f)
                close()
            }
        }.build()
        return _Eyeglasses!!
    }

@Suppress("ObjectPropertyName")
private var _Eyeglasses: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Eyeglasses: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(104f, 164f)
                arcToRelative(36f, 36f, 0f, true, true, -36f, -36f)
                arcTo(36f, 36f, 0f, false, true, 104f, 164f)
                close()
                moveToRelative(84f, -36f)
                arcToRelative(36f, 36f, 0f, true, false, 36f, 36f)
                arcTo(36f, 36f, 0f, false, false, 188f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineToRelative(58.08f)
                arcTo(44f, 44f, 0f, false, false, 145.68f, 152f)
                horizontalLineTo(110.32f)
                arcTo(44f, 44f, 0f, false, false, 40f, 130.08f)
                verticalLineTo(72f)
                arcTo(16f, 16f, 0f, false, true, 56f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                arcTo(32f, 32f, 0f, false, false, 24f, 72f)
                verticalLineToRelative(92f)
                arcToRelative(44f, 44f, 0f, false, false, 87.81f, 4f)
                horizontalLineToRelative(32.38f)
                arcTo(44f, 44f, 0f, false, false, 232f, 164f)
                verticalLineTo(72f)
                arcTo(32f, 32f, 0f, false, false, 200f, 40f)
                close()
                moveTo(68f, 192f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 68f, 192f)
                close()
                moveToRelative(120f, 0f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 188f, 192f)
                close()
            }
        }.build()
        return _Eyeglasses!!
    }

@Suppress("ObjectPropertyName")
private var _Eyeglasses: ImageVector? = null

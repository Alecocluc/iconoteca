package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Sunglasses: ImageVector
    get() {
        if (_Sunglasses != null) {
            return _Sunglasses!!
        }
        _Sunglasses = ImageVector.Builder(
            name = "Sunglasses",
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
                verticalLineToRelative(60f)
                horizontalLineTo(36f)
                verticalLineTo(72f)
                arcTo(20f, 20f, 0f, false, true, 56f, 52f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                arcTo(28f, 28f, 0f, false, false, 28f, 72f)
                verticalLineToRelative(92f)
                arcToRelative(40f, 40f, 0f, false, false, 80f, 0f)
                verticalLineTo(140f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(24f)
                arcToRelative(40f, 40f, 0f, false, false, 80f, 0f)
                verticalLineTo(72f)
                arcTo(28f, 28f, 0f, false, false, 200f, 44f)
                close()
                moveTo(36f, 164f)
                verticalLineTo(140f)
                horizontalLineToRelative(2.34f)
                lineToRelative(49.27f, 49.26f)
                arcTo(32f, 32f, 0f, false, true, 36f, 164f)
                close()
                moveToRelative(64f, 0f)
                arcToRelative(31.83f, 31.83f, 0f, false, true, -6.74f, 19.61f)
                lineTo(49.66f, 140f)
                horizontalLineTo(100f)
                close()
                moveToRelative(56f, 0f)
                verticalLineTo(140f)
                horizontalLineToRelative(2.34f)
                lineToRelative(49.27f, 49.26f)
                arcTo(32f, 32f, 0f, false, true, 156f, 164f)
                close()
                moveToRelative(57.26f, 19.61f)
                lineTo(169.66f, 140f)
                horizontalLineTo(220f)
                verticalLineToRelative(24f)
                arcTo(31.83f, 31.83f, 0f, false, true, 213.26f, 183.61f)
                close()
            }
        }.build()
        return _Sunglasses!!
    }

@Suppress("ObjectPropertyName")
private var _Sunglasses: ImageVector? = null

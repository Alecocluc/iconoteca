package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Sunglasses: ImageVector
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
                moveTo(200f, 42f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                arcToRelative(18f, 18f, 0f, false, true, 18f, 18f)
                verticalLineToRelative(58f)
                horizontalLineTo(38f)
                verticalLineTo(72f)
                arcTo(18f, 18f, 0f, false, true, 56f, 54f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                arcTo(30f, 30f, 0f, false, false, 26f, 72f)
                verticalLineToRelative(92f)
                arcToRelative(42f, 42f, 0f, false, false, 84f, 0f)
                verticalLineTo(142f)
                horizontalLineToRelative(36f)
                verticalLineToRelative(22f)
                arcToRelative(42f, 42f, 0f, false, false, 84f, 0f)
                verticalLineTo(72f)
                arcTo(30f, 30f, 0f, false, false, 200f, 42f)
                close()
                moveTo(38f, 164f)
                verticalLineTo(142.48f)
                lineTo(84.53f, 189f)
                arcTo(30f, 30f, 0f, false, true, 38f, 164f)
                close()
                moveToRelative(60f, 0f)
                arcToRelative(29.83f, 29.83f, 0f, false, true, -5f, 16.53f)
                lineTo(54.48f, 142f)
                horizontalLineTo(98f)
                close()
                moveToRelative(60f, 0f)
                verticalLineTo(142.48f)
                lineTo(204.53f, 189f)
                arcTo(30f, 30f, 0f, false, true, 158f, 164f)
                close()
                moveToRelative(55f, 16.53f)
                lineTo(174.48f, 142f)
                horizontalLineTo(218f)
                verticalLineToRelative(22f)
                arcTo(29.83f, 29.83f, 0f, false, true, 213f, 180.53f)
                close()
            }
        }.build()
        return _Sunglasses!!
    }

@Suppress("ObjectPropertyName")
private var _Sunglasses: ImageVector? = null

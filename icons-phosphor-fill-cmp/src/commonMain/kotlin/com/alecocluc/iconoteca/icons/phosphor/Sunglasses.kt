package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Sunglasses: ImageVector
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
                moveTo(200f, 40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, 16f)
                verticalLineToRelative(56f)
                horizontalLineTo(40f)
                verticalLineTo(72f)
                arcTo(16f, 16f, 0f, false, true, 56f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                arcTo(32f, 32f, 0f, false, false, 24f, 72f)
                verticalLineToRelative(92f)
                arcToRelative(44f, 44f, 0f, false, false, 88f, 0f)
                verticalLineTo(144f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(20f)
                arcToRelative(44f, 44f, 0f, false, false, 88f, 0f)
                verticalLineTo(72f)
                arcTo(32f, 32f, 0f, false, false, 200f, 40f)
                close()
                moveTo(93.66f, 181.66f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-24f, -24f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineToRelative(24f, 24f)
                arcTo(8f, 8f, 0f, false, true, 93.66f, 181.66f)
                close()
                moveToRelative(120f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-24f, -24f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineToRelative(24f, 24f)
                arcTo(8f, 8f, 0f, false, true, 213.66f, 181.66f)
                close()
            }
        }.build()
        return _Sunglasses!!
    }

@Suppress("ObjectPropertyName")
private var _Sunglasses: ImageVector? = null

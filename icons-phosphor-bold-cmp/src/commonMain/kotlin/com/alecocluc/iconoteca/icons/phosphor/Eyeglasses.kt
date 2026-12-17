package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Eyeglasses: ImageVector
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
                moveTo(200f, 36f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(50.46f)
                arcTo(47.94f, 47.94f, 0f, false, false, 142.75f, 148f)
                horizontalLineToRelative(-29.5f)
                arcTo(47.94f, 47.94f, 0f, false, false, 44f, 122.46f)
                verticalLineTo(72f)
                arcTo(12f, 12f, 0f, false, true, 56f, 60f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                arcTo(36f, 36f, 0f, false, false, 20f, 72f)
                verticalLineToRelative(92f)
                arcToRelative(48f, 48f, 0f, false, false, 95.32f, 8f)
                horizontalLineToRelative(25.36f)
                arcTo(48f, 48f, 0f, false, false, 236f, 164f)
                verticalLineTo(72f)
                arcTo(36f, 36f, 0f, false, false, 200f, 36f)
                close()
                moveTo(68f, 188f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 68f, 188f)
                close()
                moveToRelative(120f, 0f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 188f, 188f)
                close()
            }
        }.build()
        return _Eyeglasses!!
    }

@Suppress("ObjectPropertyName")
private var _Eyeglasses: ImageVector? = null

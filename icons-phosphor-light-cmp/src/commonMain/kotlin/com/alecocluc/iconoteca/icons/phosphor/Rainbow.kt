package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Rainbow: ImageVector
    get() {
        if (_Rainbow != null) {
            return _Rainbow!!
        }
        _Rainbow = ImageVector.Builder(
            name = "Rainbow",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(182f, 168f)
                verticalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(168f)
                arcToRelative(42f, 42f, 0f, false, false, -84f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(168f)
                arcToRelative(54f, 54f, 0f, false, true, 108f, 0f)
                close()
                moveTo(128f, 82f)
                arcToRelative(86.1f, 86.1f, 0f, false, false, -86f, 86f)
                verticalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(168f)
                arcToRelative(74f, 74f, 0f, false, true, 148f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(168f)
                arcTo(86.1f, 86.1f, 0f, false, false, 128f, 82f)
                close()
                moveToRelative(0f, -32f)
                arcTo(118.13f, 118.13f, 0f, false, false, 10f, 168f)
                verticalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(168f)
                arcToRelative(106f, 106f, 0f, false, true, 212f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(168f)
                arcTo(118.13f, 118.13f, 0f, false, false, 128f, 50f)
                close()
            }
        }.build()
        return _Rainbow!!
    }

@Suppress("ObjectPropertyName")
private var _Rainbow: ImageVector? = null

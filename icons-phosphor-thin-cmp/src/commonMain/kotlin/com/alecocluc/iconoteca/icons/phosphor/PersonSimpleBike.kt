package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PersonSimpleBike: ImageVector
    get() {
        if (_PersonSimpleBike != null) {
            return _PersonSimpleBike!!
        }
        _PersonSimpleBike = ImageVector.Builder(
            name = "PersonSimpleBike",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164f, 76f)
                arcToRelative(24f, 24f, 0f, true, false, -24f, -24f)
                arcTo(24f, 24f, 0f, false, false, 164f, 76f)
                close()
                moveToRelative(0f, -40f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 164f, 36f)
                close()
                moveToRelative(36f, 104f)
                arcToRelative(36f, 36f, 0f, true, false, 36f, 36f)
                arcTo(36f, 36f, 0f, false, false, 200f, 140f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 200f, 204f)
                close()
                moveTo(56f, 140f)
                arcToRelative(36f, 36f, 0f, true, false, 36f, 36f)
                arcTo(36f, 36f, 0f, false, false, 56f, 140f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 56f, 204f)
                close()
                moveToRelative(136f, -88f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, -2.83f, -1.17f)
                lineTo(120f, 85.66f)
                lineTo(93.66f, 112f)
                lineToRelative(37.17f, 37.17f)
                arcTo(4f, 4f, 0f, false, true, 132f, 152f)
                verticalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(153.66f)
                lineTo(85.17f, 114.83f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -5.66f)
                lineToRelative(32f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineTo(153.66f, 108f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                close()
            }
        }.build()
        return _PersonSimpleBike!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSimpleBike: ImageVector? = null

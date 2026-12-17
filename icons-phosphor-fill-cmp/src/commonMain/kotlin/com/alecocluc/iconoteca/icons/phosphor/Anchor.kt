package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Anchor: ImageVector
    get() {
        if (_Anchor != null) {
            return _Anchor!!
        }
        _Anchor = ImageVector.Builder(
            name = "Anchor",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 144f)
                arcToRelative(56.06f, 56.06f, 0f, false, true, -56f, 56f)
                arcToRelative(32f, 32f, 0f, false, false, -32f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                arcToRelative(32f, 32f, 0f, false, false, -32f, -32f)
                arcToRelative(56.06f, 56.06f, 0f, false, true, -56f, -56f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, 40f)
                arcToRelative(47.79f, 47.79f, 0f, false, true, 32f, 12.27f)
                verticalLineTo(128f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(32f)
                verticalLineTo(82.83f)
                arcToRelative(28f, 28f, 0f, true, true, 16f, 0f)
                verticalLineTo(112f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(136f)
                verticalLineToRelative(68.27f)
                arcTo(47.79f, 47.79f, 0f, false, true, 168f, 184f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, -40f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _Anchor!!
    }

@Suppress("ObjectPropertyName")
private var _Anchor: ImageVector? = null

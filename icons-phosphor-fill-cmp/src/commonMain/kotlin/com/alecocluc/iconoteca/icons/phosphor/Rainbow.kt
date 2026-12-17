package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Rainbow: ImageVector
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
                moveTo(128f, 48f)
                arcTo(120.13f, 120.13f, 0f, false, false, 8f, 168f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(240f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(168f)
                arcTo(120.13f, 120.13f, 0f, false, false, 128f, 48f)
                close()
                moveToRelative(32f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                arcToRelative(24f, 24f, 0f, false, false, -48f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                arcToRelative(40f, 40f, 0f, false, true, 80f, 0f)
                arcTo(8f, 8f, 0f, false, true, 160f, 176f)
                close()
                moveToRelative(32f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                arcToRelative(56f, 56f, 0f, false, false, -112f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                arcToRelative(72f, 72f, 0f, false, true, 144f, 0f)
                arcTo(8f, 8f, 0f, false, true, 192f, 176f)
                close()
                moveToRelative(32f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                arcToRelative(88f, 88f, 0f, false, false, -176f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                arcToRelative(104f, 104f, 0f, false, true, 208f, 0f)
                arcTo(8f, 8f, 0f, false, true, 224f, 176f)
                close()
            }
        }.build()
        return _Rainbow!!
    }

@Suppress("ObjectPropertyName")
private var _Rainbow: ImageVector? = null

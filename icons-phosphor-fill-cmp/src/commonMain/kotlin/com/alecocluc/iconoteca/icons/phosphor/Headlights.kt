package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Headlights: ImageVector
    get() {
        if (_Headlights != null) {
            return _Headlights!!
        }
        _Headlights = ImageVector.Builder(
            name = "Headlights",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 80f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(168f)
                arcTo(8f, 8f, 0f, false, true, 160f, 80f)
                close()
                moveToRelative(80f, 88f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(0f, -64f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(128f, 48f)
                horizontalLineTo(88.9f)
                curveTo(44.62f, 48f, 8.33f, 83.62f, 8f, 127.39f)
                arcTo(80f, 80f, 0f, false, false, 88f, 208f)
                horizontalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 128f, 48f)
                close()
            }
        }.build()
        return _Headlights!!
    }

@Suppress("ObjectPropertyName")
private var _Headlights: ImageVector? = null

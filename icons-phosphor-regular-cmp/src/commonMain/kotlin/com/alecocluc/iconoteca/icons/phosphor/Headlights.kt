package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.Headlights: ImageVector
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
                moveTo(144f, 64f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(88f)
                arcTo(80f, 80f, 0f, false, true, 8f, 127.39f)
                curveTo(8.33f, 83.62f, 44.62f, 48f, 88.9f, 48f)
                horizontalLineTo(128f)
                arcTo(16f, 16f, 0f, false, true, 144f, 64f)
                close()
                moveToRelative(-16f, 0f)
                horizontalLineTo(88.9f)
                curveTo(53.38f, 64f, 24.26f, 92.49f, 24f, 127.51f)
                arcTo(64f, 64f, 0f, false, false, 88f, 192f)
                horizontalLineToRelative(40f)
                close()
            }
        }.build()
        return _Headlights!!
    }

@Suppress("ObjectPropertyName")
private var _Headlights: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Headlights: ImageVector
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
                moveTo(162f, 80f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(72f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(168f)
                arcTo(6f, 6f, 0f, false, true, 162f, 80f)
                close()
                moveToRelative(78f, 90f)
                horizontalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(0f, -64f)
                horizontalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(0f, 32f)
                horizontalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(142f, 64f)
                verticalLineTo(192f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(88f)
                arcToRelative(78f, 78f, 0f, false, true, -78f, -78.59f)
                curveTo(10.32f, 84.73f, 45.71f, 50f, 88.9f, 50f)
                horizontalLineTo(128f)
                arcTo(14f, 14f, 0f, false, true, 142f, 64f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(88.9f)
                curveTo(52.28f, 62f, 22.27f, 91.38f, 22f, 127.5f)
                arcTo(66f, 66f, 0f, false, false, 88f, 194f)
                horizontalLineToRelative(40f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                close()
            }
        }.build()
        return _Headlights!!
    }

@Suppress("ObjectPropertyName")
private var _Headlights: ImageVector? = null

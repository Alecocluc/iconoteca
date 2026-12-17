package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ChalkboardSimple: ImageVector
    get() {
        if (_ChalkboardSimple != null) {
            return _ChalkboardSimple!!
        }
        _ChalkboardSimple = ImageVector.Builder(
            name = "ChalkboardSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26f, 168f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, true, 40f, 42f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, 14f)
                verticalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
                moveToRelative(220f, 32f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(98f)
                verticalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                verticalLineToRelative(26f)
                horizontalLineToRelative(50f)
                arcTo(6f, 6f, 0f, false, true, 246f, 200f)
                close()
                moveToRelative(-120f, -6f)
                horizontalLineToRelative(52f)
                verticalLineTo(174f)
                horizontalLineTo(126f)
                close()
            }
        }.build()
        return _ChalkboardSimple!!
    }

@Suppress("ObjectPropertyName")
private var _ChalkboardSimple: ImageVector? = null

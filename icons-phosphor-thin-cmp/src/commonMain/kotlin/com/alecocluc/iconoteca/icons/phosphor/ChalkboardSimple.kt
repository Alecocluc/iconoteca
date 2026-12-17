package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ChalkboardSimple: ImageVector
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
                moveTo(28f, 168f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, true, 40f, 44f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(216f, 32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(116f)
                verticalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(28f)
                horizontalLineToRelative(52f)
                arcTo(4f, 4f, 0f, false, true, 244f, 200f)
                close()
                moveToRelative(-120f, -4f)
                horizontalLineToRelative(56f)
                verticalLineTo(172f)
                horizontalLineTo(124f)
                close()
            }
        }.build()
        return _ChalkboardSimple!!
    }

@Suppress("ObjectPropertyName")
private var _ChalkboardSimple: ImageVector? = null

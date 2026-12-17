package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.BracketsSquare: ImageVector
    get() {
        if (_BracketsSquare != null) {
            return _BracketsSquare!!
        }
        _BracketsSquare = ImageVector.Builder(
            name = "BracketsSquare",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(44f, 44f)
                verticalLineTo(212f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                close()
                moveToRelative(172f, -8f)
                horizontalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(36f)
                verticalLineTo(212f)
                horizontalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(40f)
                arcTo(4f, 4f, 0f, false, false, 216f, 36f)
                close()
            }
        }.build()
        return _BracketsSquare!!
    }

@Suppress("ObjectPropertyName")
private var _BracketsSquare: ImageVector? = null

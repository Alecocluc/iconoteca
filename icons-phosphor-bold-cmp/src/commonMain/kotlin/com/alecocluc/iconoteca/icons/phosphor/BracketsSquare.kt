package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.BracketsSquare: ImageVector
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
                moveTo(52f, 52f)
                verticalLineTo(204f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, true, 40f, 28f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                close()
                moveTo(216f, 28f)
                horizontalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(28f)
                verticalLineTo(204f)
                horizontalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 216f, 28f)
                close()
            }
        }.build()
        return _BracketsSquare!!
    }

@Suppress("ObjectPropertyName")
private var _BracketsSquare: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.BracketsSquare: ImageVector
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
                moveTo(46f, 46f)
                verticalLineTo(210f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                close()
                moveTo(216f, 34f)
                horizontalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(34f)
                verticalLineTo(210f)
                horizontalLineTo(176f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(40f)
                arcTo(6f, 6f, 0f, false, false, 216f, 34f)
                close()
            }
        }.build()
        return _BracketsSquare!!
    }

@Suppress("ObjectPropertyName")
private var _BracketsSquare: ImageVector? = null

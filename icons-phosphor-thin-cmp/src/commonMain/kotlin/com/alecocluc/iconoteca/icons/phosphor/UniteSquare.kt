package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.UniteSquare: ImageVector
    get() {
        if (_UniteSquare != null) {
            return _UniteSquare!!
        }
        _UniteSquare = ImageVector.Builder(
            name = "UniteSquare",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 92f)
                horizontalLineTo(164f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(92f)
                verticalLineToRelative(52f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(96f)
                arcTo(4f, 4f, 0f, false, false, 216f, 92f)
                close()
                moveTo(153.66f, 212f)
                lineTo(44f, 102.34f)
                verticalLineTo(49.66f)
                lineTo(206.34f, 212f)
                close()
                moveTo(49.66f, 44f)
                horizontalLineToRelative(52.68f)
                lineTo(212f, 153.66f)
                verticalLineToRelative(52.68f)
                close()
                moveTo(212f, 142.34f)
                lineTo(169.66f, 100f)
                horizontalLineTo(212f)
                close()
                moveToRelative(-56f, -56f)
                lineTo(113.66f, 44f)
                horizontalLineTo(156f)
                close()
                moveTo(44f, 113.66f)
                lineTo(86.34f, 156f)
                horizontalLineTo(44f)
                close()
                moveToRelative(56f, 56f)
                lineTo(142.34f, 212f)
                horizontalLineTo(100f)
                close()
            }
        }.build()
        return _UniteSquare!!
    }

@Suppress("ObjectPropertyName")
private var _UniteSquare: ImageVector? = null

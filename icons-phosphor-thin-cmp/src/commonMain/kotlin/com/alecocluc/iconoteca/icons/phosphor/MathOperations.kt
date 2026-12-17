package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MathOperations: ImageVector
    get() {
        if (_MathOperations != null) {
            return _MathOperations!!
        }
        _MathOperations = ImageVector.Builder(
            name = "MathOperations",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(108f, 72f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(64f)
                arcTo(4f, 4f, 0f, false, true, 108f, 72f)
                close()
                moveToRelative(-4f, 108f)
                horizontalLineTo(76f)
                verticalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(28f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(68f)
                verticalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(188f)
                horizontalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(48f, -8f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveToRelative(64f, 24f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(157.17f, 98.83f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 0f)
                lineTo(184f, 77.66f)
                lineToRelative(21.17f, 21.17f)
                arcToRelative(4f, 4f, 0f, true, false, 5.66f, -5.66f)
                lineTo(189.66f, 72f)
                lineToRelative(21.17f, -21.17f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, -5.66f)
                lineTo(184f, 66.34f)
                lineTo(162.83f, 45.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineTo(178.34f, 72f)
                lineTo(157.17f, 93.17f)
                arcTo(4f, 4f, 0f, false, false, 157.17f, 98.83f)
                close()
            }
        }.build()
        return _MathOperations!!
    }

@Suppress("ObjectPropertyName")
private var _MathOperations: ImageVector? = null

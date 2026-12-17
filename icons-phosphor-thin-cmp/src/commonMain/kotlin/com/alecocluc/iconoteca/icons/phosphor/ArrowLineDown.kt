package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowLineDown: ImageVector
    get() {
        if (_ArrowLineDown != null) {
            return _ArrowLineDown!!
        }
        _ArrowLineDown = ImageVector.Builder(
            name = "ArrowLineDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(53.17f, 114.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(124f, 174.34f)
                verticalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(174.34f)
                lineToRelative(65.17f, -65.17f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, 5.66f)
                lineToRelative(-72f, 72f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                close()
                moveTo(216f, 212f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
        }.build()
        return _ArrowLineDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineDown: ImageVector? = null

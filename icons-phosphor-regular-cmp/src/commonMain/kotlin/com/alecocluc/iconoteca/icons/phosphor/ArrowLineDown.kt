package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowLineDown: ImageVector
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
                moveTo(50.34f, 117.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(120f, 164.69f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(164.69f)
                lineToRelative(58.34f, -58.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineToRelative(-72f, 72f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                close()
                moveTo(216f, 208f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
            }
        }.build()
        return _ArrowLineDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineDown: ImageVector? = null

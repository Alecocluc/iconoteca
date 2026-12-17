package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowsInSimple: ImageVector
    get() {
        if (_ArrowsInSimple != null) {
            return _ArrowsInSimple!!
        }
        _ArrowsInSimple = ImageVector.Builder(
            name = "ArrowsInSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.66f, 53.66f)
                lineTo(163.31f, 104f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(144f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(92.69f)
                lineToRelative(50.34f, -50.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                close()
                moveTo(112f, 136f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(92.69f)
                lineTo(42.34f, 202.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineTo(104f, 163.31f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(144f)
                arcTo(8f, 8f, 0f, false, false, 112f, 136f)
                close()
            }
        }.build()
        return _ArrowsInSimple!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsInSimple: ImageVector? = null

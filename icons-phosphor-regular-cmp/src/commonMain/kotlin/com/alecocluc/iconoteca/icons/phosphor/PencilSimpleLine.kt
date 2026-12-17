package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.PencilSimpleLine: ImageVector
    get() {
        if (_PencilSimpleLine != null) {
            return _PencilSimpleLine!!
        }
        _PencilSimpleLine = ImageVector.Builder(
            name = "PencilSimpleLine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(227.32f, 73.37f)
                lineTo(182.63f, 28.69f)
                arcToRelative(16f, 16f, 0f, false, false, -22.63f, 0f)
                lineTo(36.69f, 152f)
                arcTo(15.86f, 15.86f, 0f, false, false, 32f, 163.31f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(115.32f)
                lineToRelative(112f, -112f)
                arcTo(16f, 16f, 0f, false, false, 227.32f, 73.37f)
                close()
                moveTo(92.69f, 208f)
                horizontalLineTo(48f)
                verticalLineTo(163.31f)
                lineToRelative(88f, -88f)
                lineTo(180.69f, 120f)
                close()
                moveTo(192f, 108.69f)
                lineTo(147.32f, 64f)
                lineToRelative(24f, -24f)
                lineTo(216f, 84.69f)
                close()
            }
        }.build()
        return _PencilSimpleLine!!
    }

@Suppress("ObjectPropertyName")
private var _PencilSimpleLine: ImageVector? = null

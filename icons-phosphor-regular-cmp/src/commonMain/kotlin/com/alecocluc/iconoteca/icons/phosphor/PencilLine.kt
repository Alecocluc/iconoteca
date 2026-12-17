package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.PencilLine: ImageVector
    get() {
        if (_PencilLine != null) {
            return _PencilLine!!
        }
        _PencilLine = ImageVector.Builder(
            name = "PencilLine",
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
                moveTo(136f, 75.31f)
                lineTo(152.69f, 92f)
                lineTo(68f, 176.69f)
                lineTo(51.31f, 160f)
                close()
                moveTo(48f, 208f)
                verticalLineTo(179.31f)
                lineTo(76.69f, 208f)
                close()
                moveToRelative(48f, -3.31f)
                lineTo(79.32f, 188f)
                lineTo(164f, 103.31f)
                lineTo(180.69f, 120f)
                close()
                moveToRelative(96f, -96f)
                lineTo(147.32f, 64f)
                lineToRelative(24f, -24f)
                lineTo(216f, 84.69f)
                close()
            }
        }.build()
        return _PencilLine!!
    }

@Suppress("ObjectPropertyName")
private var _PencilLine: ImageVector? = null

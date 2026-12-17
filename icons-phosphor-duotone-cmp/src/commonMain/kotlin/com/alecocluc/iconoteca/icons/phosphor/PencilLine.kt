package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PencilLine: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(221.66f, 90.34f)
                lineTo(192f, 120f)
                lineTo(136f, 64f)
                lineToRelative(29.66f, -29.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.31f, 0f)
                lineTo(221.66f, 79f)
                arcTo(8f, 8f, 0f, false, true, 221.66f, 90.34f)
                close()
            }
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
                moveTo(79.32f, 188f)
                lineTo(164f, 103.31f)
                lineTo(180.69f, 120f)
                lineTo(96f, 204.69f)
                close()
                moveTo(68f, 176.69f)
                lineTo(51.31f, 160f)
                lineTo(136f, 75.31f)
                lineTo(152.69f, 92f)
                close()
                moveToRelative(-20f, 2.62f)
                lineTo(76.69f, 208f)
                horizontalLineTo(48f)
                close()
                moveToRelative(144f, -70.62f)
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

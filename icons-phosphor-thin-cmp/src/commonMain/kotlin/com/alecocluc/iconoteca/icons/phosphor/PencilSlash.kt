package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PencilSlash: ImageVector
    get() {
        if (_PencilSlash != null) {
            return _PencilSlash!!
        }
        _PencilSlash = ImageVector.Builder(
            name = "PencilSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(51f, 37.31f)
                arcTo(4f, 4f, 0f, false, false, 45f, 42.69f)
                lineTo(95.81f, 98.54f)
                lineToRelative(-56.3f, 56.29f)
                arcTo(12f, 12f, 0f, false, false, 36f, 163.31f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(92.69f)
                arcToRelative(11.93f, 11.93f, 0f, false, false, 8.48f, -3.51f)
                lineToRelative(53.36f, -53.36f)
                lineTo(205f, 218.69f)
                arcToRelative(4f, 4f, 0f, true, false, 5.92f, -5.38f)
                close()
                moveToRelative(71.52f, 90.56f)
                lineTo(68f, 182.34f)
                lineTo(45.66f, 160f)
                lineToRelative(55.54f, -55.54f)
                close()
                moveTo(44f, 208f)
                verticalLineTo(169.66f)
                lineTo(86.34f, 212f)
                horizontalLineTo(48f)
                arcTo(4f, 4f, 0f, false, true, 44f, 208f)
                close()
                moveToRelative(52f, 2.34f)
                lineTo(73.66f, 188f)
                lineToRelative(54.2f, -54.21f)
                lineToRelative(21.28f, 23.41f)
                close()
                moveTo(224.49f, 76.2f)
                lineTo(179.8f, 31.52f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineTo(121.16f, 73.19f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.65f)
                lineTo(136f, 69.66f)
                lineTo(158.35f, 92f)
                lineToRelative(-10.52f, 10.52f)
                arcToRelative(4f, 4f, 0f, true, false, 5.65f, 5.66f)
                lineTo(164f, 97.66f)
                lineTo(186.35f, 120f)
                lineTo(174.5f, 131.85f)
                arcToRelative(4f, 4f, 0f, true, false, 5.65f, 5.66f)
                lineToRelative(44.34f, -44.34f)
                arcTo(12f, 12f, 0f, false, false, 224.49f, 76.2f)
                close()
                moveToRelative(-5.66f, 11.31f)
                lineTo(192f, 114.34f)
                lineTo(141.66f, 64f)
                lineToRelative(26.83f, -26.83f)
                arcToRelative(4.1f, 4.1f, 0f, false, true, 5.66f, 0f)
                lineToRelative(44.68f, 44.69f)
                arcTo(4f, 4f, 0f, false, true, 218.83f, 87.51f)
                close()
            }
        }.build()
        return _PencilSlash!!
    }

@Suppress("ObjectPropertyName")
private var _PencilSlash: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PencilSimpleSlash: ImageVector
    get() {
        if (_PencilSimpleSlash != null) {
            return _PencilSimpleSlash!!
        }
        _PencilSimpleSlash = ImageVector.Builder(
            name = "PencilSimpleSlash",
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
                moveTo(95.52f, 210.83f)
                arcTo(4.06f, 4.06f, 0f, false, true, 92.69f, 212f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(163.31f)
                arcToRelative(4f, 4f, 0f, false, true, 1.17f, -2.82f)
                lineToRelative(56f, -56f)
                lineToRelative(47.94f, 52.74f)
                close()
                moveToRelative(129f, -134.63f)
                lineTo(179.8f, 31.52f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineTo(121.16f, 73.19f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.65f)
                lineTo(136f, 69.66f)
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
        return _PencilSimpleSlash!!
    }

@Suppress("ObjectPropertyName")
private var _PencilSimpleSlash: ImageVector? = null

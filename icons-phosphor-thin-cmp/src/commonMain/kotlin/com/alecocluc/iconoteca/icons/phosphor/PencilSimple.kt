package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PencilSimple: ImageVector
    get() {
        if (_PencilSimple != null) {
            return _PencilSimple!!
        }
        _PencilSimple = ImageVector.Builder(
            name = "PencilSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224.49f, 76.2f)
                lineTo(179.8f, 31.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineTo(133.17f, 61.17f)
                horizontalLineToRelative(0f)
                lineTo(39.52f, 154.83f)
                arcTo(11.9f, 11.9f, 0f, false, false, 36f, 163.31f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(92.69f)
                arcToRelative(12f, 12f, 0f, false, false, 8.48f, -3.51f)
                lineTo(224.48f, 93.17f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -17f)
                close()
                moveToRelative(-129f, 134.63f)
                arcTo(4f, 4f, 0f, false, true, 92.69f, 212f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(163.31f)
                arcToRelative(4f, 4f, 0f, false, true, 1.17f, -2.83f)
                lineTo(136f, 69.65f)
                lineTo(186.34f, 120f)
                close()
                moveTo(218.83f, 87.51f)
                lineTo(192f, 114.34f)
                lineTo(141.66f, 64f)
                lineToRelative(26.82f, -26.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineToRelative(44.69f, 44.68f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                close()
            }
        }.build()
        return _PencilSimple!!
    }

@Suppress("ObjectPropertyName")
private var _PencilSimple: ImageVector? = null

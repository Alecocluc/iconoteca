package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PencilLine: ImageVector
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
                moveTo(224.49f, 76.2f)
                lineTo(179.8f, 31.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineTo(39.51f, 154.83f)
                arcTo(12f, 12f, 0f, false, false, 36f, 163.31f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(105.66f)
                lineTo(224.49f, 93.17f)
                arcTo(12f, 12f, 0f, false, false, 224.49f, 76.2f)
                close()
                moveTo(73.66f, 188f)
                lineTo(164f, 97.66f)
                lineTo(186.35f, 120f)
                lineTo(96f, 210.34f)
                close()
                moveTo(68f, 182.34f)
                lineTo(45.66f, 160f)
                lineTo(136f, 69.66f)
                lineTo(158.35f, 92f)
                close()
                moveTo(44f, 208f)
                verticalLineTo(169.66f)
                lineToRelative(21.17f, 21.17f)
                horizontalLineToRelative(0f)
                lineTo(86.34f, 212f)
                horizontalLineTo(48f)
                arcTo(4f, 4f, 0f, false, true, 44f, 208f)
                close()
                moveTo(218.83f, 87.51f)
                lineTo(192f, 114.34f)
                lineTo(141.66f, 64f)
                lineToRelative(26.83f, -26.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineToRelative(44.68f, 44.69f)
                arcTo(4f, 4f, 0f, false, true, 218.83f, 87.51f)
                close()
            }
        }.build()
        return _PencilLine!!
    }

@Suppress("ObjectPropertyName")
private var _PencilLine: ImageVector? = null

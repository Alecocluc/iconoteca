package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Pen: ImageVector
    get() {
        if (_Pen != null) {
            return _Pen!!
        }
        _Pen = ImageVector.Builder(
            name = "Pen",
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
                horizontalLineTo(92.69f)
                arcToRelative(11.93f, 11.93f, 0f, false, false, 8.48f, -3.51f)
                lineToRelative(88.67f, -88.67f)
                lineToRelative(5.73f, 23f)
                lineToRelative(-38.39f, 38.4f)
                arcToRelative(4f, 4f, 0f, true, false, 5.65f, 5.66f)
                lineToRelative(40f, -40f)
                arcToRelative(4f, 4f, 0f, false, false, 1.06f, -3.8f)
                lineToRelative(-7.46f, -29.8f)
                lineToRelative(28.06f, -28.06f)
                arcTo(12f, 12f, 0f, false, false, 224.49f, 76.2f)
                close()
                moveTo(44f, 208f)
                verticalLineTo(169.66f)
                lineTo(86.35f, 212f)
                horizontalLineTo(48f)
                arcTo(4f, 4f, 0f, false, true, 44f, 208f)
                close()
                moveToRelative(52f, 2.34f)
                lineTo(45.66f, 160f)
                lineTo(136f, 69.66f)
                lineTo(186.35f, 120f)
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
        return _Pen!!
    }

@Suppress("ObjectPropertyName")
private var _Pen: ImageVector? = null

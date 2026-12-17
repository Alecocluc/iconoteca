package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Syringe: ImageVector
    get() {
        if (_Syringe != null) {
            return _Syringe!!
        }
        _Syringe = ImageVector.Builder(
            name = "Syringe",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(234.83f, 69.17f)
                lineToRelative(-48f, -48f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineTo(202.34f, 48f)
                lineTo(168f, 82.34f)
                lineTo(130.83f, 45.17f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, 5.66f)
                lineTo(134.34f, 60f)
                lineTo(47.51f, 146.83f)
                arcTo(12f, 12f, 0f, false, false, 44f, 155.31f)
                verticalLineToRelative(51f)
                lineTo(21.17f, 229.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineTo(49.66f, 212f)
                horizontalLineToRelative(51f)
                arcToRelative(11.93f, 11.93f, 0f, false, false, 8.48f, -3.51f)
                lineTo(196f, 121.66f)
                lineToRelative(9.17f, 9.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, -5.66f)
                lineTo(173.66f, 88f)
                lineTo(208f, 53.66f)
                lineToRelative(21.17f, 21.17f)
                arcToRelative(4f, 4f, 0f, true, false, 5.66f, -5.66f)
                close()
                moveTo(103.51f, 202.83f)
                arcToRelative(4f, 4f, 0f, false, true, -2.82f, 1.17f)
                horizontalLineTo(52f)
                verticalLineTo(155.31f)
                arcToRelative(4f, 4f, 0f, false, true, 1.17f, -2.82f)
                lineTo(74f, 131.66f)
                lineToRelative(23.17f, 23.17f)
                arcToRelative(4f, 4f, 0f, true, false, 5.66f, -5.66f)
                lineTo(79.66f, 126f)
                lineTo(98f, 107.66f)
                lineToRelative(23.17f, 23.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, -5.66f)
                lineTo(103.66f, 102f)
                lineTo(140f, 65.66f)
                lineToRelative(25.17f, 25.17f)
                horizontalLineToRelative(0f)
                lineTo(190.34f, 116f)
                close()
            }
        }.build()
        return _Syringe!!
    }

@Suppress("ObjectPropertyName")
private var _Syringe: ImageVector? = null

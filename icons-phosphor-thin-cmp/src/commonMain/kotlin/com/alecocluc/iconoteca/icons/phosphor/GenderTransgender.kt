package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GenderTransgender: ImageVector
    get() {
        if (_GenderTransgender != null) {
            return _GenderTransgender!!
        }
        _GenderTransgender = ImageVector.Builder(
            name = "GenderTransgender",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 36f)
                horizontalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(38.34f)
                lineTo(168f, 82.35f)
                lineTo(146.83f, 61.18f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, 5.65f)
                lineTo(162.34f, 88f)
                lineToRelative(-21.17f, 21.18f)
                arcToRelative(68.16f, 68.16f, 0f, true, false, 5.65f, 5.66f)
                lineTo(168f, 93.67f)
                lineToRelative(21.17f, 21.17f)
                arcToRelative(4f, 4f, 0f, true, false, 5.66f, -5.66f)
                lineTo(173.66f, 88f)
                lineTo(212f, 49.66f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(40f)
                arcTo(4f, 4f, 0f, false, false, 216f, 36f)
                close()
                moveTo(138.43f, 202.45f)
                arcTo(60f, 60f, 0f, true, true, 156f, 160f)
                arcTo(60.07f, 60.07f, 0f, false, true, 138.43f, 202.45f)
                close()
            }
        }.build()
        return _GenderTransgender!!
    }

@Suppress("ObjectPropertyName")
private var _GenderTransgender: ImageVector? = null

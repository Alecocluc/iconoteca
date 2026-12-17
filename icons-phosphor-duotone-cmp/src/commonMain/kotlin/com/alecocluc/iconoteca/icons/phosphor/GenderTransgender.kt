package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GenderTransgender: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(141.25f, 205.25f)
                arcToRelative(64f, 64f, 0f, true, true, 0f, -90.5f)
                arcTo(64f, 64f, 0f, false, true, 141.25f, 205.25f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 32f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(28.69f)
                lineTo(168f, 76.69f)
                lineTo(149.66f, 58.35f)
                arcToRelative(8f, 8f, 0f, true, false, -11.32f, 11.31f)
                lineTo(156.69f, 88f)
                lineToRelative(-15.76f, 15.76f)
                arcToRelative(71.94f, 71.94f, 0f, true, false, 11.32f, 11.31f)
                lineTo(168f, 99.33f)
                lineToRelative(18.34f, 18.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.31f)
                lineTo(179.31f, 88f)
                lineTo(208f, 59.32f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(40f)
                arcTo(8f, 8f, 0f, false, false, 216f, 32f)
                close()
                moveTo(135.6f, 199.63f)
                arcTo(56f, 56f, 0f, true, true, 152f, 160f)
                arcTo(56.08f, 56.08f, 0f, false, true, 135.6f, 199.63f)
                close()
            }
        }.build()
        return _GenderTransgender!!
    }

@Suppress("ObjectPropertyName")
private var _GenderTransgender: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.GenderTransgender: ImageVector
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
                moveTo(127.92f, 150f)
                arcToRelative(24f, 24f, 0f, true, true, -22f, -22f)
                arcTo(24f, 24f, 0f, false, true, 127.92f, 150f)
                close()
                moveTo(216f, 40f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, true, 56f, 24f)
                horizontalLineTo(200f)
                arcTo(16f, 16f, 0f, false, true, 216f, 40f)
                close()
                moveTo(192f, 72f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(156.27f)
                arcTo(8.17f, 8.17f, 0f, false, false, 148f, 71.47f)
                arcTo(8f, 8f, 0f, false, false, 156f, 80f)
                horizontalLineToRelative(8.69f)
                lineTo(148f, 96.69f)
                lineTo(137.66f, 86.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.49f, 0.18f)
                arcToRelative(8.22f, 8.22f, 0f, false, false, 0.41f, 11.37f)
                lineTo(136.69f, 108f)
                lineTo(126f, 118.64f)
                arcTo(40f, 40f, 0f, true, false, 137.36f, 130f)
                lineTo(148f, 119.31f)
                lineToRelative(10.34f, 10.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.71f, -0.43f)
                arcToRelative(8.2f, 8.2f, 0f, false, false, -0.6f, -11.1f)
                lineTo(159.31f, 108f)
                lineTo(176f, 91.31f)
                verticalLineToRelative(8.42f)
                arcToRelative(8.18f, 8.18f, 0f, false, false, 7.47f, 8.25f)
                arcToRelative(8f, 8f, 0f, false, false, 8.53f, -8f)
                close()
            }
        }.build()
        return _GenderTransgender!!
    }

@Suppress("ObjectPropertyName")
private var _GenderTransgender: ImageVector? = null

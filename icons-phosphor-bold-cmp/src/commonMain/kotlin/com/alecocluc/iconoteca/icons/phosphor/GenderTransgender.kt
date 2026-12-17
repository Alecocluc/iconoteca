package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GenderTransgender: ImageVector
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
                moveTo(216f, 28f)
                horizontalLineTo(172f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(15f)
                lineTo(168f, 71f)
                lineTo(152.49f, 55.52f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineTo(151f, 88f)
                lineTo(140.58f, 98.46f)
                arcToRelative(76f, 76f, 0f, true, false, 17f, 17f)
                lineTo(168f, 105f)
                lineToRelative(15.51f, 15.52f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                lineTo(185f, 88f)
                lineToRelative(19f, -19f)
                verticalLineTo(84f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 216f, 28f)
                close()
                moveTo(132.77f, 196.8f)
                arcTo(52f, 52f, 0f, true, true, 148f, 160f)
                arcTo(52.05f, 52.05f, 0f, false, true, 132.77f, 196.8f)
                close()
            }
        }.build()
        return _GenderTransgender!!
    }

@Suppress("ObjectPropertyName")
private var _GenderTransgender: ImageVector? = null

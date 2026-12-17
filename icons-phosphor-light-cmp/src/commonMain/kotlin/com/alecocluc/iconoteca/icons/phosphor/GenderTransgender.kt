package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.GenderTransgender: ImageVector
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
                moveTo(216f, 34f)
                horizontalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(33.52f)
                lineTo(168f, 79.52f)
                lineTo(148.24f, 59.76f)
                arcToRelative(6f, 6f, 0f, true, false, -8.48f, 8.49f)
                lineTo(159.52f, 88f)
                lineToRelative(-18.46f, 18.46f)
                arcToRelative(69.94f, 69.94f, 0f, true, false, 8.49f, 8.48f)
                lineTo(168f, 96.5f)
                lineToRelative(19.76f, 19.76f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, -8.49f)
                lineTo(176.48f, 88f)
                lineTo(210f, 54.49f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(40f)
                arcTo(6f, 6f, 0f, false, false, 216f, 34f)
                close()
                moveTo(137f, 201f)
                arcToRelative(58f, 58f, 0f, true, true, 17f, -41f)
                arcTo(58f, 58f, 0f, false, true, 137f, 201f)
                close()
            }
        }.build()
        return _GenderTransgender!!
    }

@Suppress("ObjectPropertyName")
private var _GenderTransgender: ImageVector? = null

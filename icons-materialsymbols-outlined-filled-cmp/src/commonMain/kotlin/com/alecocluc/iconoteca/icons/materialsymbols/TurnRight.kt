package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TurnRight: ImageVector
    get() {
        if (_TurnRight != null) {
            return _TurnRight!!
        }
        _TurnRight = ImageVector.Builder(
            name = "TurnRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 800f)
                lineTo(280f, 432f)
                quadTo(280f, 407.25f, 297.63f, 389.62f)
                quadTo(315.25f, 372f, 340f, 372f)
                lineTo(726f, 372f)
                lineTo(636f, 282f)
                lineTo(678f, 240f)
                lineTo(840f, 402f)
                lineTo(678f, 564f)
                lineTo(636f, 522f)
                lineTo(726f, 432f)
                lineTo(340f, 432f)
                lineTo(340f, 800f)
                lineTo(280f, 800f)
                close()
            }
        }.build()
        return _TurnRight!!
    }

@Suppress("ObjectPropertyName")
private var _TurnRight: ImageVector? = null

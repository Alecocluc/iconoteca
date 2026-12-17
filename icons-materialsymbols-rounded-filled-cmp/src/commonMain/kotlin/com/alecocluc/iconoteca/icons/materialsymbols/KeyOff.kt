package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.KeyOff: ImageVector
    get() {
        if (_KeyOff != null) {
            return _KeyOff!!
        }
        _KeyOff = ImageVector.Builder(
            name = "KeyOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(792f, 878f)
                lineTo(494f, 580f)
                quadTo(465f, 649f, 405.5f, 684.5f)
                quadTo(346f, 720f, 280f, 720f)
                quadTo(180f, 720f, 110f, 650f)
                quadTo(40f, 580f, 40f, 480f)
                quadTo(40f, 414f, 74f, 355.5f)
                quadTo(108f, 297f, 177f, 263f)
                lineTo(82f, 168f)
                quadTo(73f, 159f, 73f, 147f)
                quadTo(73f, 135f, 82f, 126f)
                quadTo(91f, 117f, 103.5f, 117f)
                quadTo(116f, 117f, 125f, 126f)
                lineTo(835f, 835f)
                quadTo(844f, 844f, 843.5f, 856.5f)
                quadTo(843f, 869f, 834f, 878f)
                quadTo(825f, 887f, 813f, 887f)
                quadTo(801f, 887f, 792f, 878f)
                close()
                moveTo(906f, 489f)
                quadTo(904f, 494f, 899f, 499f)
                lineTo(795f, 603f)
                quadTo(790f, 608f, 785.5f, 610f)
                quadTo(781f, 612f, 774f, 612f)
                quadTo(767f, 612f, 762.5f, 610f)
                quadTo(758f, 608f, 753f, 603f)
                lineTo(690f, 540f)
                lineTo(657f, 573f)
                lineTo(490f, 405f)
                lineTo(835f, 405f)
                quadTo(841f, 405f, 846f, 407f)
                quadTo(851f, 409f, 856f, 414f)
                lineTo(899f, 457f)
                quadTo(904f, 462f, 906f, 467f)
                quadTo(908f, 472f, 908f, 478f)
                quadTo(908f, 484f, 906f, 489f)
                close()
                moveTo(280f, 609f)
                quadTo(334f, 609f, 368.5f, 574f)
                quadTo(403f, 539f, 408f, 495f)
                lineTo(386f, 472.5f)
                quadTo(364f, 450f, 337f, 423.5f)
                quadTo(310f, 397f, 288f, 374.5f)
                lineTo(266f, 352f)
                quadTo(222f, 356f, 186.5f, 391f)
                quadTo(151f, 426f, 151f, 480f)
                quadTo(151f, 534f, 188.5f, 571.5f)
                quadTo(226f, 609f, 280f, 609f)
                close()
            }
        }.build()
        return _KeyOff!!
    }

@Suppress("ObjectPropertyName")
private var _KeyOff: ImageVector? = null

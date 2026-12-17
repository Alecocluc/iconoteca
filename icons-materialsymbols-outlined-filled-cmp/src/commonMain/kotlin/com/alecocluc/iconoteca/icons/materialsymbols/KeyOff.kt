package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.KeyOff: ImageVector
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
                moveTo(815f, 900f)
                lineTo(494f, 580f)
                quadTo(465f, 649f, 405.5f, 684.5f)
                quadTo(346f, 720f, 280f, 720f)
                quadTo(180f, 720f, 110f, 650f)
                quadTo(40f, 580f, 40f, 480f)
                quadTo(40f, 414f, 74f, 355.5f)
                quadTo(108f, 297f, 177f, 263f)
                lineTo(61f, 147f)
                lineTo(104f, 105f)
                lineTo(858f, 857f)
                lineTo(815f, 900f)
                close()
                moveTo(847f, 405f)
                lineTo(920f, 478f)
                lineTo(774f, 624f)
                lineTo(690f, 540f)
                lineTo(657f, 573f)
                lineTo(565f, 480f)
                lineTo(490f, 405f)
                lineTo(847f, 405f)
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

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.KeyOff: ImageVector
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
                lineTo(497f, 583f)
                lineTo(491f, 583f)
                quadTo(460f, 656f, 403f, 688f)
                quadTo(346f, 720f, 280f, 720f)
                quadTo(180f, 720f, 110f, 650f)
                quadTo(40f, 580f, 40f, 480f)
                quadTo(40f, 414f, 75f, 355f)
                quadTo(110f, 296f, 177f, 264f)
                lineTo(61f, 147f)
                lineTo(104f, 105f)
                lineTo(858f, 857f)
                lineTo(815f, 900f)
                close()
                moveTo(847f, 377f)
                lineTo(960f, 490f)
                lineTo(793f, 643f)
                lineTo(705f, 579f)
                lineTo(682f, 596f)
                lineTo(639f, 553f)
                lineTo(706f, 505f)
                lineTo(789f, 566f)
                lineTo(873f, 488f)
                lineTo(822f, 437f)
                lineTo(522f, 437f)
                lineTo(462f, 377f)
                lineTo(847f, 377f)
                close()
                moveTo(280f, 660f)
                quadTo(331f, 660f, 379.5f, 626.5f)
                quadTo(428f, 593f, 447f, 533f)
                lineTo(387.5f, 473.5f)
                lineTo(335f, 421f)
                lineTo(282.5f, 368.5f)
                lineTo(223f, 309f)
                quadTo(159f, 331f, 129.5f, 380f)
                quadTo(100f, 429f, 100f, 480f)
                quadTo(100f, 555f, 152.5f, 607.5f)
                quadTo(205f, 660f, 280f, 660f)
                close()
                moveTo(232f, 528f)
                quadTo(212f, 508f, 212f, 480f)
                quadTo(212f, 452f, 232f, 432f)
                quadTo(252f, 412f, 280f, 412f)
                quadTo(309f, 412f, 328.5f, 432f)
                quadTo(348f, 452f, 348f, 480f)
                quadTo(348f, 508f, 328f, 528f)
                quadTo(308f, 548f, 280f, 548f)
                quadTo(252f, 548f, 232f, 528f)
                close()
            }
        }.build()
        return _KeyOff!!
    }

@Suppress("ObjectPropertyName")
private var _KeyOff: ImageVector? = null

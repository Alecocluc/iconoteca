package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Concierge: ImageVector
    get() {
        if (_Concierge != null) {
            return _Concierge!!
        }
        _Concierge = ImageVector.Builder(
            name = "Concierge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400f, 880f)
                lineTo(400f, 820f)
                lineTo(920f, 820f)
                lineTo(920f, 880f)
                lineTo(400f, 880f)
                close()
                moveTo(440f, 760f)
                quadTo(440f, 679f, 491f, 618.5f)
                quadTo(542f, 558f, 620f, 544f)
                lineTo(620f, 520f)
                quadTo(620f, 503f, 631.5f, 491.5f)
                quadTo(643f, 480f, 660f, 480f)
                quadTo(677f, 480f, 688.5f, 491.5f)
                quadTo(700f, 503f, 700f, 520f)
                lineTo(700f, 544f)
                quadTo(777f, 558f, 828.5f, 618.5f)
                quadTo(880f, 679f, 880f, 760f)
                lineTo(440f, 760f)
                close()
                moveTo(40f, 518f)
                lineTo(194f, 518f)
                lineTo(194f, 124f)
                lineTo(40f, 124f)
                lineTo(40f, 518f)
                close()
                moveTo(255f, 518f)
                lineTo(349f, 518f)
                lineTo(639f, 409f)
                quadTo(653f, 404f, 660.5f, 392.5f)
                quadTo(668f, 381f, 668f, 367f)
                quadTo(668f, 350f, 655.5f, 337.5f)
                quadTo(643f, 325f, 626f, 325f)
                lineTo(528f, 325f)
                lineTo(412f, 363f)
                lineTo(402f, 335f)
                lineTo(518f, 295f)
                lineTo(820f, 295f)
                quadTo(845f, 295f, 862.5f, 277.5f)
                quadTo(880f, 260f, 880f, 235f)
                lineTo(880f, 188f)
                lineTo(566f, 92f)
                lineTo(255f, 181f)
                lineTo(255f, 518f)
                close()
            }
        }.build()
        return _Concierge!!
    }

@Suppress("ObjectPropertyName")
private var _Concierge: ImageVector? = null

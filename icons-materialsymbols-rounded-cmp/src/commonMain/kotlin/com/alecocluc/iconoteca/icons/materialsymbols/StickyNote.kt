package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.StickyNote: ImageVector
    get() {
        if (_StickyNote != null) {
            return _StickyNote!!
        }
        _StickyNote = ImageVector.Builder(
            name = "StickyNote",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 614f)
                quadTo(840f, 626.44f, 835f, 637.72f)
                quadTo(830f, 649f, 822f, 657f)
                lineTo(657f, 822f)
                quadTo(649f, 830f, 637.72f, 835f)
                quadTo(626.44f, 840f, 614f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(609f, 780f)
                lineTo(609f, 697f)
                quadTo(609f, 662f, 635.5f, 635.5f)
                quadTo(662f, 609f, 697f, 609f)
                lineTo(780f, 609f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(609f, 780f)
                close()
                moveTo(450f, 381f)
                lineTo(450f, 609f)
                quadTo(450f, 621.75f, 458.68f, 630.37f)
                quadTo(467.35f, 639f, 480.18f, 639f)
                quadTo(493f, 639f, 501.5f, 630.37f)
                quadTo(510f, 621.75f, 510f, 609f)
                lineTo(510f, 381f)
                lineTo(609f, 381f)
                quadTo(621.75f, 381f, 630.38f, 372.32f)
                quadTo(639f, 363.65f, 639f, 350.82f)
                quadTo(639f, 338f, 630.38f, 329.5f)
                quadTo(621.75f, 321f, 609f, 321f)
                lineTo(351f, 321f)
                quadTo(338.25f, 321f, 329.63f, 329.68f)
                quadTo(321f, 338.35f, 321f, 351.18f)
                quadTo(321f, 364f, 329.63f, 372.5f)
                quadTo(338.25f, 381f, 351f, 381f)
                lineTo(450f, 381f)
                close()
                moveTo(609f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _StickyNote!!
    }

@Suppress("ObjectPropertyName")
private var _StickyNote: ImageVector? = null

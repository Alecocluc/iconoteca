package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TiltArrowUp: ImageVector
    get() {
        if (_TiltArrowUp != null) {
            return _TiltArrowUp!!
        }
        _TiltArrowUp = ImageVector.Builder(
            name = "TiltArrowUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(155f, 840f)
                quadTo(126f, 840f, 108f, 817.5f)
                quadTo(90f, 795f, 96f, 767f)
                lineTo(230f, 167f)
                quadTo(235f, 147f, 251.5f, 133.5f)
                quadTo(268f, 120f, 289f, 120f)
                lineTo(671f, 120f)
                quadTo(692f, 120f, 708.5f, 133.5f)
                quadTo(725f, 147f, 730f, 167f)
                lineTo(864f, 767f)
                quadTo(870f, 795f, 852f, 817.5f)
                quadTo(834f, 840f, 805f, 840f)
                lineTo(155f, 840f)
                close()
                moveTo(450f, 433f)
                lineTo(450f, 660f)
                lineTo(510f, 660f)
                lineTo(510f, 433f)
                lineTo(584f, 507f)
                lineTo(626f, 465f)
                lineTo(480f, 319f)
                lineTo(334f, 465f)
                lineTo(376f, 507f)
                lineTo(450f, 433f)
                close()
            }
        }.build()
        return _TiltArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _TiltArrowUp: ImageVector? = null

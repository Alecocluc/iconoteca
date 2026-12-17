package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowsMoreUp: ImageVector
    get() {
        if (_ArrowsMoreUp != null) {
            return _ArrowsMoreUp!!
        }
        _ArrowsMoreUp = ImageVector.Builder(
            name = "ArrowsMoreUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(488.5f, 751.37f)
                quadTo(480f, 742.75f, 480f, 730f)
                lineTo(480f, 400f)
                lineTo(150f, 400f)
                quadTo(137.25f, 400f, 128.63f, 391.32f)
                quadTo(120f, 382.65f, 120f, 369.82f)
                quadTo(120f, 357f, 128.63f, 348.5f)
                quadTo(137.25f, 340f, 150f, 340f)
                lineTo(510f, 340f)
                quadTo(522.75f, 340f, 531.38f, 348.62f)
                quadTo(540f, 357.25f, 540f, 370f)
                lineTo(540f, 730f)
                quadTo(540f, 742.75f, 531.32f, 751.37f)
                quadTo(522.65f, 760f, 509.82f, 760f)
                quadTo(497f, 760f, 488.5f, 751.37f)
                close()
                moveTo(708.5f, 531.37f)
                quadTo(700f, 522.75f, 700f, 510f)
                lineTo(700f, 180f)
                lineTo(370f, 180f)
                quadTo(357.25f, 180f, 348.63f, 171.32f)
                quadTo(340f, 162.65f, 340f, 149.82f)
                quadTo(340f, 137f, 348.63f, 128.5f)
                quadTo(357.25f, 120f, 370f, 120f)
                lineTo(730f, 120f)
                quadTo(742.75f, 120f, 751.38f, 128.62f)
                quadTo(760f, 137.25f, 760f, 150f)
                lineTo(760f, 510f)
                quadTo(760f, 522.75f, 751.32f, 531.37f)
                quadTo(742.65f, 540f, 729.82f, 540f)
                quadTo(717f, 540f, 708.5f, 531.37f)
                close()
            }
        }.build()
        return _ArrowsMoreUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsMoreUp: ImageVector? = null

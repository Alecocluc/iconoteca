package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.StickyNote2: ImageVector
    get() {
        if (_StickyNote2 != null) {
            return _StickyNote2!!
        }
        _StickyNote2 = ImageVector.Builder(
            name = "StickyNote2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(580f, 780f)
                lineTo(780f, 580f)
                lineTo(610f, 580f)
                quadTo(597.25f, 580f, 588.63f, 588.62f)
                quadTo(580f, 597.25f, 580f, 610f)
                lineTo(580f, 780f)
                close()
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 155.25f, 137.63f, 137.62f)
                quadTo(155.25f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804.75f, 120f, 822.38f, 137.62f)
                quadTo(840f, 155.25f, 840f, 180f)
                lineTo(840f, 575f)
                quadTo(840f, 587.44f, 835f, 598.72f)
                quadTo(830f, 610f, 822f, 618f)
                lineTo(618f, 822f)
                quadTo(610f, 830f, 598.72f, 835f)
                quadTo(587.44f, 840f, 575f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(330f, 540f)
                lineTo(440f, 540f)
                quadTo(452.75f, 540f, 461.38f, 531.32f)
                quadTo(470f, 522.65f, 470f, 509.82f)
                quadTo(470f, 497f, 461.38f, 488.5f)
                quadTo(452.75f, 480f, 440f, 480f)
                lineTo(330f, 480f)
                quadTo(317.25f, 480f, 308.63f, 488.68f)
                quadTo(300f, 497.35f, 300f, 510.18f)
                quadTo(300f, 523f, 308.63f, 531.5f)
                quadTo(317.25f, 540f, 330f, 540f)
                close()
                moveTo(330f, 380f)
                lineTo(630f, 380f)
                quadTo(642.75f, 380f, 651.38f, 371.32f)
                quadTo(660f, 362.65f, 660f, 349.82f)
                quadTo(660f, 337f, 651.38f, 328.5f)
                quadTo(642.75f, 320f, 630f, 320f)
                lineTo(330f, 320f)
                quadTo(317.25f, 320f, 308.63f, 328.68f)
                quadTo(300f, 337.35f, 300f, 350.18f)
                quadTo(300f, 363f, 308.63f, 371.5f)
                quadTo(317.25f, 380f, 330f, 380f)
                close()
            }
        }.build()
        return _StickyNote2!!
    }

@Suppress("ObjectPropertyName")
private var _StickyNote2: ImageVector? = null

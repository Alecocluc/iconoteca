package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.WaterfallChart: ImageVector
    get() {
        if (_WaterfallChart != null) {
            return _WaterfallChart!!
        }
        _WaterfallChart = ImageVector.Builder(
            name = "WaterfallChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(135f, 785.12f)
                quadTo(120f, 770.25f, 120f, 749f)
                lineTo(120f, 626f)
                quadTo(120f, 604.75f, 134.82f, 589.87f)
                quadTo(149.65f, 575f, 170.82f, 575f)
                quadTo(192f, 575f, 207f, 589.87f)
                quadTo(222f, 604.75f, 222f, 626f)
                lineTo(222f, 749f)
                quadTo(222f, 770.25f, 207.18f, 785.12f)
                quadTo(192.35f, 800f, 171.18f, 800f)
                quadTo(150f, 800f, 135f, 785.12f)
                close()
                moveTo(342f, 537.12f)
                quadTo(327f, 522.25f, 327f, 501f)
                lineTo(327f, 417f)
                quadTo(327f, 396.17f, 341.82f, 381.58f)
                quadTo(356.65f, 367f, 377.82f, 367f)
                quadTo(399f, 367f, 413.5f, 381.87f)
                quadTo(428f, 396.75f, 428f, 418f)
                lineTo(428f, 502f)
                quadTo(428f, 522.83f, 413.38f, 537.42f)
                quadTo(398.76f, 552f, 377.88f, 552f)
                quadTo(357f, 552f, 342f, 537.12f)
                close()
                moveTo(548f, 329.12f)
                quadTo(533f, 314.25f, 533f, 293f)
                lineTo(533f, 210f)
                quadTo(533f, 189.17f, 547.82f, 174.58f)
                quadTo(562.65f, 160f, 583.82f, 160f)
                quadTo(605f, 160f, 619.5f, 174.87f)
                quadTo(634f, 189.75f, 634f, 211f)
                lineTo(634f, 294f)
                quadTo(634f, 314.83f, 619.38f, 329.42f)
                quadTo(604.76f, 344f, 583.88f, 344f)
                quadTo(563f, 344f, 548f, 329.12f)
                close()
                moveTo(754f, 785.12f)
                quadTo(739f, 770.25f, 739f, 749f)
                lineTo(739f, 210f)
                quadTo(739f, 189.17f, 753.82f, 174.58f)
                quadTo(768.65f, 160f, 789.82f, 160f)
                quadTo(811f, 160f, 825.5f, 174.87f)
                quadTo(840f, 189.75f, 840f, 211f)
                lineTo(840f, 750f)
                quadTo(840f, 770.83f, 825.38f, 785.42f)
                quadTo(810.76f, 800f, 789.88f, 800f)
                quadTo(769f, 800f, 754f, 785.12f)
                close()
            }
        }.build()
        return _WaterfallChart!!
    }

@Suppress("ObjectPropertyName")
private var _WaterfallChart: ImageVector? = null

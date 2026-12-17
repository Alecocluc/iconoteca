package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CalendarMeal: ImageVector
    get() {
        if (_CalendarMeal != null) {
            return _CalendarMeal!!
        }
        _CalendarMeal = ImageVector.Builder(
            name = "CalendarMeal",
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
                lineTo(120f, 160f)
                quadTo(120f, 136f, 138f, 118f)
                quadTo(156f, 100f, 180f, 100f)
                lineTo(245f, 100f)
                lineTo(245f, 40f)
                lineTo(310f, 40f)
                lineTo(310f, 100f)
                lineTo(650f, 100f)
                lineTo(650f, 40f)
                lineTo(715f, 40f)
                lineTo(715f, 100f)
                lineTo(780f, 100f)
                quadTo(804f, 100f, 822f, 118f)
                quadTo(840f, 136f, 840f, 160f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(780f, 780f)
                lineTo(780f, 160f)
                lineTo(180f, 160f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                close()
                moveTo(365f, 680f)
                lineTo(415f, 680f)
                lineTo(415f, 520f)
                quadTo(443.17f, 513.14f, 461.58f, 492.07f)
                quadTo(480f, 471f, 480f, 443.31f)
                lineTo(480f, 280f)
                lineTo(440f, 280f)
                lineTo(440f, 431f)
                lineTo(410f, 431f)
                lineTo(410f, 280f)
                lineTo(370f, 280f)
                lineTo(370f, 431f)
                lineTo(340f, 431f)
                lineTo(340f, 280f)
                lineTo(300f, 280f)
                lineTo(300f, 443f)
                quadTo(300f, 471f, 318.42f, 492.07f)
                quadTo(336.83f, 513.14f, 365f, 520f)
                lineTo(365f, 680f)
                close()
                moveTo(610f, 680f)
                lineTo(660f, 680f)
                lineTo(660f, 280f)
                quadTo(610f, 280f, 580f, 310f)
                quadTo(550f, 340f, 550f, 390f)
                lineTo(550f, 520f)
                lineTo(610f, 520f)
                lineTo(610f, 680f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 160f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _CalendarMeal!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarMeal: ImageVector? = null

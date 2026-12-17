package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BackgroundDotLarge: ImageVector
    get() {
        if (_BackgroundDotLarge != null) {
            return _BackgroundDotLarge!!
        }
        _BackgroundDotLarge = ImageVector.Builder(
            name = "BackgroundDotLarge",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(375.5f, 655.5f)
                quadTo(390f, 641f, 390f, 620f)
                quadTo(390f, 599f, 375.5f, 584.5f)
                quadTo(361f, 570f, 340f, 570f)
                quadTo(319f, 570f, 304.5f, 584.5f)
                quadTo(290f, 599f, 290f, 620f)
                quadTo(290f, 641f, 304.5f, 655.5f)
                quadTo(319f, 670f, 340f, 670f)
                quadTo(361f, 670f, 375.5f, 655.5f)
                close()
                moveTo(375.5f, 375.5f)
                quadTo(390f, 361f, 390f, 340f)
                quadTo(390f, 319f, 375.5f, 304.5f)
                quadTo(361f, 290f, 340f, 290f)
                quadTo(319f, 290f, 304.5f, 304.5f)
                quadTo(290f, 319f, 290f, 340f)
                quadTo(290f, 361f, 304.5f, 375.5f)
                quadTo(319f, 390f, 340f, 390f)
                quadTo(361f, 390f, 375.5f, 375.5f)
                close()
                moveTo(655.5f, 655.5f)
                quadTo(670f, 641f, 670f, 620f)
                quadTo(670f, 599f, 655.5f, 584.5f)
                quadTo(641f, 570f, 620f, 570f)
                quadTo(599f, 570f, 584.5f, 584.5f)
                quadTo(570f, 599f, 570f, 620f)
                quadTo(570f, 641f, 584.5f, 655.5f)
                quadTo(599f, 670f, 620f, 670f)
                quadTo(641f, 670f, 655.5f, 655.5f)
                close()
                moveTo(655.5f, 375.5f)
                quadTo(670f, 361f, 670f, 340f)
                quadTo(670f, 319f, 655.5f, 304.5f)
                quadTo(641f, 290f, 620f, 290f)
                quadTo(599f, 290f, 584.5f, 304.5f)
                quadTo(570f, 319f, 570f, 340f)
                quadTo(570f, 361f, 584.5f, 375.5f)
                quadTo(599f, 390f, 620f, 390f)
                quadTo(641f, 390f, 655.5f, 375.5f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
            }
        }.build()
        return _BackgroundDotLarge!!
    }

@Suppress("ObjectPropertyName")
private var _BackgroundDotLarge: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ToysAndGames: ImageVector
    get() {
        if (_ToysAndGames != null) {
            return _ToysAndGames!!
        }
        _ToysAndGames = ImageVector.Builder(
            name = "ToysAndGames",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(840f, 690f)
                lineTo(840f, 880f)
                lineTo(120f, 880f)
                lineTo(120f, 690f)
                lineTo(156f, 690f)
                quadTo(170f, 702f, 187.5f, 708.5f)
                quadTo(205f, 715f, 224f, 715f)
                quadTo(269f, 715f, 299.5f, 684.5f)
                quadTo(330f, 654f, 330f, 609f)
                quadTo(330f, 564f, 299.5f, 533.5f)
                quadTo(269f, 503f, 224f, 503f)
                quadTo(205f, 503f, 187.5f, 509.5f)
                quadTo(170f, 516f, 156f, 528f)
                lineTo(120f, 528f)
                lineTo(120f, 333f)
                lineTo(339f, 333f)
                quadTo(326f, 313f, 320.5f, 290.5f)
                quadTo(315f, 268f, 315f, 245f)
                quadTo(315f, 176f, 363f, 128f)
                quadTo(411f, 80f, 480f, 80f)
                quadTo(549f, 80f, 597f, 128f)
                quadTo(645f, 176f, 645f, 245f)
                quadTo(645f, 268f, 639.5f, 290.5f)
                quadTo(634f, 313f, 621f, 333f)
                lineTo(840f, 333f)
                lineTo(840f, 528f)
                lineTo(804f, 528f)
                quadTo(790f, 516f, 772.5f, 509.5f)
                quadTo(755f, 503f, 736f, 503f)
                quadTo(691f, 503f, 660.5f, 533.5f)
                quadTo(630f, 564f, 630f, 609f)
                quadTo(630f, 654f, 660.5f, 684.5f)
                quadTo(691f, 715f, 736f, 715f)
                quadTo(755f, 715f, 772.5f, 708.5f)
                quadTo(790f, 702f, 804f, 690f)
                lineTo(840f, 690f)
                close()
            }
        }.build()
        return _ToysAndGames!!
    }

@Suppress("ObjectPropertyName")
private var _ToysAndGames: ImageVector? = null

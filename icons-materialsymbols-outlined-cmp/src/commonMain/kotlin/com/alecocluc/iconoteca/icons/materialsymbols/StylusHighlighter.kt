package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.StylusHighlighter: ImageVector
    get() {
        if (_StylusHighlighter != null) {
            return _StylusHighlighter!!
        }
        _StylusHighlighter = ImageVector.Builder(
            name = "StylusHighlighter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(281f, 634f)
                lineTo(281f, 180f)
                quadTo(281f, 155.25f, 298.69f, 137.62f)
                quadTo(316.38f, 120f, 341.22f, 120f)
                quadTo(348f, 120f, 354.58f, 121.5f)
                quadTo(361.15f, 123f, 367f, 126f)
                lineTo(644f, 260f)
                quadTo(660f, 268f, 669f, 282.47f)
                quadTo(678f, 296.94f, 678f, 314f)
                lineTo(678f, 634f)
                lineTo(281f, 634f)
                close()
                moveTo(341f, 574f)
                lineTo(618f, 574f)
                lineTo(618f, 315f)
                lineTo(341f, 181f)
                lineTo(341f, 574f)
                close()
                moveTo(160f, 840f)
                lineTo(181.27f, 782.94f)
                quadTo(189f, 761f, 207.84f, 747.5f)
                quadTo(226.68f, 734f, 250f, 734f)
                lineTo(710f, 734f)
                quadTo(733.32f, 734f, 752.16f, 747.5f)
                quadTo(771f, 761f, 778.73f, 782.94f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(341f, 574f)
                lineTo(618f, 574f)
                lineTo(341f, 574f)
                close()
            }
        }.build()
        return _StylusHighlighter!!
    }

@Suppress("ObjectPropertyName")
private var _StylusHighlighter: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.InvertColors: ImageVector
    get() {
        if (_InvertColors != null) {
            return _InvertColors!!
        }
        _InvertColors = ImageVector.Builder(
            name = "InvertColors",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 840f)
                quadTo(348f, 840f, 254f, 748.5f)
                quadTo(160f, 657f, 160f, 525f)
                quadTo(160f, 459f, 185f, 402.5f)
                quadTo(210f, 346f, 254f, 302f)
                lineTo(448f, 111f)
                quadTo(455f, 104f, 463.5f, 101f)
                quadTo(472f, 98f, 480f, 98f)
                quadTo(488f, 98f, 496.5f, 101f)
                quadTo(505f, 104f, 512f, 111f)
                lineTo(706f, 302f)
                quadTo(750f, 346f, 775f, 402.5f)
                quadTo(800f, 459f, 800f, 525f)
                quadTo(800f, 656f, 706.5f, 748f)
                quadTo(613f, 840f, 480f, 840f)
                close()
                moveTo(480f, 780f)
                lineTo(480f, 164f)
                lineTo(294f, 347f)
                quadTo(258f, 383f, 239f, 427f)
                quadTo(220f, 471f, 220f, 525f)
                quadTo(220f, 632f, 296.5f, 706f)
                quadTo(373f, 780f, 480f, 780f)
                close()
            }
        }.build()
        return _InvertColors!!
    }

@Suppress("ObjectPropertyName")
private var _InvertColors: ImageVector? = null

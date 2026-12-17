package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.EarbudsBattery: ImageVector
    get() {
        if (_EarbudsBattery != null) {
            return _EarbudsBattery!!
        }
        _EarbudsBattery = ImageVector.Builder(
            name = "EarbudsBattery",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(659f, 720f)
                lineTo(659f, 273f)
                lineTo(737f, 273f)
                lineTo(737f, 240f)
                lineTo(797f, 240f)
                lineTo(797f, 273f)
                lineTo(880f, 273f)
                lineTo(880f, 720f)
                lineTo(659f, 720f)
                close()
                moveTo(719f, 660f)
                lineTo(820f, 660f)
                lineTo(719f, 660f)
                close()
                moveTo(118f, 682.89f)
                quadTo(80f, 646.78f, 80f, 594f)
                lineTo(80f, 240f)
                lineTo(220f, 240f)
                lineTo(220f, 380f)
                lineTo(120f, 380f)
                lineTo(120f, 594f)
                quadTo(120f, 630.27f, 146.5f, 654.63f)
                quadTo(173f, 679f, 210f, 679f)
                quadTo(247f, 679f, 273.5f, 654.63f)
                quadTo(300f, 630.27f, 300f, 594f)
                lineTo(300f, 365f)
                quadTo(300f, 312.22f, 338f, 276.11f)
                quadTo(376f, 240f, 430f, 240f)
                quadTo(484f, 240f, 522f, 276.11f)
                quadTo(560f, 312.22f, 560f, 365f)
                lineTo(560f, 719f)
                lineTo(420f, 719f)
                lineTo(420f, 579f)
                lineTo(520f, 579f)
                lineTo(520f, 365f)
                quadTo(520f, 328.73f, 493.5f, 304.37f)
                quadTo(467f, 280f, 430f, 280f)
                quadTo(393f, 280f, 366.5f, 304.37f)
                quadTo(340f, 328.73f, 340f, 365f)
                lineTo(340f, 594f)
                quadTo(340f, 646.78f, 302f, 682.89f)
                quadTo(264f, 719f, 210f, 719f)
                quadTo(156f, 719f, 118f, 682.89f)
                close()
                moveTo(719f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 333f)
                lineTo(719f, 333f)
                lineTo(719f, 660f)
                close()
            }
        }.build()
        return _EarbudsBattery!!
    }

@Suppress("ObjectPropertyName")
private var _EarbudsBattery: ImageVector? = null

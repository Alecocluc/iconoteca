package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Stockpot: ImageVector
    get() {
        if (_Stockpot != null) {
            return _Stockpot!!
        }
        _Stockpot = ImageVector.Builder(
            name = "Stockpot",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210f, 800f)
                quadTo(172.5f, 800f, 146.25f, 773.75f)
                quadTo(120f, 747.5f, 120f, 710f)
                lineTo(120f, 332f)
                quadTo(120f, 318.83f, 128.63f, 309.91f)
                quadTo(137.25f, 301f, 150f, 301f)
                lineTo(809f, 301f)
                quadTo(822.17f, 301f, 831.09f, 309.91f)
                quadTo(840f, 318.83f, 840f, 332f)
                lineTo(840f, 710f)
                quadTo(840f, 747.5f, 813.75f, 773.75f)
                quadTo(787.5f, 800f, 750f, 800f)
                lineTo(210f, 800f)
                close()
                moveTo(180f, 361f)
                lineTo(180f, 710f)
                quadTo(180f, 722.75f, 188.63f, 731.37f)
                quadTo(197.25f, 740f, 210f, 740f)
                lineTo(750f, 740f)
                quadTo(762.75f, 740f, 771.38f, 731.37f)
                quadTo(780f, 722.75f, 780f, 710f)
                lineTo(780f, 361f)
                lineTo(180f, 361f)
                close()
                moveTo(370f, 200f)
                lineTo(370f, 150f)
                quadTo(370f, 137.25f, 378.63f, 128.62f)
                quadTo(387.25f, 120f, 400f, 120f)
                lineTo(560f, 120f)
                quadTo(572.75f, 120f, 581.38f, 128.62f)
                quadTo(590f, 137.25f, 590f, 150f)
                lineTo(590f, 200f)
                lineTo(810f, 200f)
                quadTo(822.75f, 200f, 831.38f, 208.68f)
                quadTo(840f, 217.35f, 840f, 230.18f)
                quadTo(840f, 243f, 831.09f, 252f)
                quadTo(822.17f, 261f, 809f, 261f)
                lineTo(150f, 261f)
                quadTo(137.25f, 261f, 128.63f, 252.12f)
                quadTo(120f, 243.25f, 120f, 230.12f)
                quadTo(120f, 217f, 128.91f, 208.5f)
                quadTo(137.82f, 200f, 151f, 200f)
                lineTo(370f, 200f)
                close()
                moveTo(480f, 550f)
                close()
            }
        }.build()
        return _Stockpot!!
    }

@Suppress("ObjectPropertyName")
private var _Stockpot: ImageVector? = null

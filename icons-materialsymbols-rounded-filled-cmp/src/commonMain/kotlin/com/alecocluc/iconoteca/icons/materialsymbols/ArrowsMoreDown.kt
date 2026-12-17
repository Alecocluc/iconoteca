package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowsMoreDown: ImageVector
    get() {
        if (_ArrowsMoreDown != null) {
            return _ArrowsMoreDown!!
        }
        _ArrowsMoreDown = ImageVector.Builder(
            name = "ArrowsMoreDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(230f, 840f)
                quadTo(217.25f, 840f, 208.63f, 831.37f)
                quadTo(200f, 822.75f, 200f, 810f)
                lineTo(200f, 450f)
                quadTo(200f, 437.25f, 208.68f, 428.62f)
                quadTo(217.35f, 420f, 230.18f, 420f)
                quadTo(243f, 420f, 251.5f, 428.62f)
                quadTo(260f, 437.25f, 260f, 450f)
                lineTo(260f, 780f)
                lineTo(590f, 780f)
                quadTo(602.75f, 780f, 611.38f, 788.68f)
                quadTo(620f, 797.35f, 620f, 810.18f)
                quadTo(620f, 823f, 611.38f, 831.5f)
                quadTo(602.75f, 840f, 590f, 840f)
                lineTo(230f, 840f)
                close()
                moveTo(450f, 620f)
                quadTo(437.25f, 620f, 428.63f, 611.37f)
                quadTo(420f, 602.75f, 420f, 590f)
                lineTo(420f, 230f)
                quadTo(420f, 217.25f, 428.68f, 208.62f)
                quadTo(437.35f, 200f, 450.18f, 200f)
                quadTo(463f, 200f, 471.5f, 208.62f)
                quadTo(480f, 217.25f, 480f, 230f)
                lineTo(480f, 560f)
                lineTo(810f, 560f)
                quadTo(822.75f, 560f, 831.38f, 568.68f)
                quadTo(840f, 577.35f, 840f, 590.18f)
                quadTo(840f, 603f, 831.38f, 611.5f)
                quadTo(822.75f, 620f, 810f, 620f)
                lineTo(450f, 620f)
                close()
            }
        }.build()
        return _ArrowsMoreDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsMoreDown: ImageVector? = null

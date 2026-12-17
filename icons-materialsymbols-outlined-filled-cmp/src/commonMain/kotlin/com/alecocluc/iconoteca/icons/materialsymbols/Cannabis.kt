package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Cannabis: ImageVector
    get() {
        if (_Cannabis != null) {
            return _Cannabis!!
        }
        _Cannabis = ImageVector.Builder(
            name = "Cannabis",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 880f)
                lineTo(450f, 693f)
                quadTo(403f, 717f, 356f, 739.5f)
                quadTo(309f, 762f, 256f, 762f)
                quadTo(196f, 762f, 142.5f, 736.5f)
                quadTo(89f, 711f, 40f, 678f)
                quadTo(81f, 638f, 129.5f, 609.5f)
                quadTo(178f, 581f, 235f, 576f)
                quadTo(157f, 524f, 119.5f, 438f)
                quadTo(82f, 352f, 73f, 258f)
                quadTo(151f, 256f, 222.5f, 284.5f)
                quadTo(294f, 313f, 350f, 368f)
                quadTo(348f, 359f, 348f, 349.5f)
                lineTo(348f, 331f)
                quadTo(348f, 240f, 385.5f, 158f)
                quadTo(423f, 76f, 472f, 0f)
                quadTo(531f, 72f, 571.5f, 155f)
                quadTo(612f, 238f, 612f, 331f)
                quadTo(612f, 340f, 611.5f, 349.5f)
                quadTo(611f, 359f, 610f, 368f)
                quadTo(666f, 313f, 738f, 284.5f)
                quadTo(810f, 256f, 888f, 258f)
                quadTo(878f, 352f, 841f, 437.5f)
                quadTo(804f, 523f, 726f, 576f)
                quadTo(783f, 581f, 831f, 610f)
                quadTo(879f, 639f, 920f, 678f)
                quadTo(871f, 712f, 817.5f, 737f)
                quadTo(764f, 762f, 704f, 762f)
                quadTo(651f, 762f, 604f, 739.5f)
                quadTo(557f, 717f, 510f, 693f)
                lineTo(510f, 880f)
                lineTo(450f, 880f)
                close()
            }
        }.build()
        return _Cannabis!!
    }

@Suppress("ObjectPropertyName")
private var _Cannabis: ImageVector? = null

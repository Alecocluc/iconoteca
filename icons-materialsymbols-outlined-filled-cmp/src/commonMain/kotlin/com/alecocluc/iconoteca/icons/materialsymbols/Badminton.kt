package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Badminton: ImageVector
    get() {
        if (_Badminton != null) {
            return _Badminton!!
        }
        _Badminton = ImageVector.Builder(
            name = "Badminton",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(693f, 297f)
                lineTo(584f, 188f)
                lineTo(814f, 79f)
                lineTo(830f, 232f)
                lineTo(693f, 297f)
                close()
                moveTo(785f, 378.5f)
                quadTo(770f, 375f, 759f, 364f)
                lineTo(739f, 343f)
                lineTo(836f, 297f)
                lineTo(839f, 325f)
                quadTo(841f, 341f, 834.5f, 354.5f)
                quadTo(828f, 368f, 814f, 375f)
                quadTo(800f, 382f, 785f, 378.5f)
                close()
                moveTo(80f, 291f)
                quadTo(80f, 228f, 119f, 193.5f)
                quadTo(158f, 159f, 223f, 159f)
                quadTo(291f, 159f, 352.5f, 185.5f)
                quadTo(414f, 212f, 461f, 260f)
                quadTo(491f, 291f, 509f, 329f)
                quadTo(527f, 367f, 527f, 410f)
                quadTo(527f, 442f, 517.5f, 472.5f)
                quadTo(508f, 503f, 490f, 529f)
                lineTo(798f, 838f)
                lineTo(756f, 880f)
                lineTo(449f, 573f)
                quadTo(424f, 593f, 394f, 602.5f)
                quadTo(364f, 612f, 332f, 612f)
                quadTo(290f, 612f, 252.5f, 594.5f)
                quadTo(215f, 577f, 185f, 548f)
                quadTo(133f, 497f, 106.5f, 430f)
                quadTo(80f, 363f, 80f, 291f)
                close()
            }
        }.build()
        return _Badminton!!
    }

@Suppress("ObjectPropertyName")
private var _Badminton: ImageVector? = null

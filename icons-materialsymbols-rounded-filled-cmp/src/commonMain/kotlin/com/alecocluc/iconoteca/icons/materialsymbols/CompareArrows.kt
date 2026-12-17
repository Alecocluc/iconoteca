package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CompareArrows: ImageVector
    get() {
        if (_CompareArrows != null) {
            return _CompareArrows!!
        }
        _CompareArrows = ImageVector.Builder(
            name = "CompareArrows",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(396f, 637f)
                lineTo(110f, 637f)
                quadTo(97f, 637f, 88.5f, 628.5f)
                quadTo(80f, 620f, 80f, 607f)
                quadTo(80f, 594f, 88.5f, 585.5f)
                quadTo(97f, 577f, 110f, 577f)
                lineTo(396f, 577f)
                lineTo(296f, 477f)
                quadTo(287f, 468f, 287f, 456f)
                quadTo(287f, 444f, 296f, 435f)
                quadTo(305f, 426f, 317f, 426f)
                quadTo(329f, 426f, 338f, 435f)
                lineTo(489f, 586f)
                quadTo(494f, 591f, 496f, 596f)
                quadTo(498f, 601f, 498f, 607f)
                quadTo(498f, 613f, 496f, 618f)
                quadTo(494f, 623f, 489f, 628f)
                lineTo(338f, 779f)
                quadTo(329f, 788f, 317f, 788f)
                quadTo(305f, 788f, 296f, 779f)
                quadTo(287f, 770f, 287f, 758f)
                quadTo(287f, 746f, 296f, 737f)
                lineTo(396f, 637f)
                close()
                moveTo(564f, 383f)
                lineTo(664f, 483f)
                quadTo(673f, 492f, 673f, 504f)
                quadTo(673f, 516f, 664f, 525f)
                quadTo(655f, 534f, 643f, 534f)
                quadTo(631f, 534f, 622f, 525f)
                lineTo(471f, 374f)
                quadTo(466f, 369f, 464f, 364f)
                quadTo(462f, 359f, 462f, 353f)
                quadTo(462f, 347f, 464f, 342f)
                quadTo(466f, 337f, 471f, 332f)
                lineTo(622f, 181f)
                quadTo(631f, 172f, 643f, 172f)
                quadTo(655f, 172f, 664f, 181f)
                quadTo(673f, 190f, 673f, 202f)
                quadTo(673f, 214f, 664f, 223f)
                lineTo(564f, 323f)
                lineTo(850f, 323f)
                quadTo(863f, 323f, 871.5f, 331.5f)
                quadTo(880f, 340f, 880f, 353f)
                quadTo(880f, 366f, 871.5f, 374.5f)
                quadTo(863f, 383f, 850f, 383f)
                lineTo(564f, 383f)
                close()
            }
        }.build()
        return _CompareArrows!!
    }

@Suppress("ObjectPropertyName")
private var _CompareArrows: ImageVector? = null

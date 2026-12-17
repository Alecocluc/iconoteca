package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ChairCounter: ImageVector
    get() {
        if (_ChairCounter != null) {
            return _ChairCounter!!
        }
        _ChairCounter = ImageVector.Builder(
            name = "ChairCounter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(302f, 880f)
                quadTo(294f, 880f, 288.5f, 874f)
                quadTo(283f, 868f, 283f, 860f)
                quadTo(283f, 843f, 304.5f, 825.5f)
                quadTo(326f, 808f, 363f, 796f)
                quadTo(383f, 789f, 405f, 785.5f)
                quadTo(427f, 782f, 450f, 780f)
                lineTo(450f, 675f)
                lineTo(355f, 675f)
                quadTo(342f, 675f, 333.5f, 666.5f)
                quadTo(325f, 658f, 325f, 645f)
                quadTo(325f, 632f, 333.5f, 623.5f)
                quadTo(342f, 615f, 355f, 615f)
                lineTo(450f, 615f)
                lineTo(450f, 346f)
                lineTo(376f, 346f)
                quadTo(355f, 346f, 343.5f, 334f)
                quadTo(332f, 322f, 325f, 304f)
                lineTo(230f, 304f)
                quadTo(202f, 304f, 181f, 285.5f)
                quadTo(160f, 267f, 160f, 238f)
                quadTo(160f, 172f, 203.5f, 126f)
                quadTo(247f, 80f, 313f, 80f)
                lineTo(646f, 80f)
                quadTo(712f, 80f, 756f, 126f)
                quadTo(800f, 172f, 800f, 238f)
                quadTo(800f, 267f, 779f, 285.5f)
                quadTo(758f, 304f, 729f, 304f)
                lineTo(634f, 304f)
                quadTo(627f, 321f, 616f, 333.5f)
                quadTo(605f, 346f, 584f, 346f)
                lineTo(510f, 346f)
                lineTo(510f, 615f)
                lineTo(604f, 615f)
                quadTo(617f, 615f, 625.5f, 623.5f)
                quadTo(634f, 632f, 634f, 645f)
                quadTo(634f, 658f, 625.5f, 666.5f)
                quadTo(617f, 675f, 604f, 675f)
                lineTo(510f, 675f)
                lineTo(510f, 780f)
                quadTo(533f, 782f, 555f, 785.5f)
                quadTo(577f, 789f, 597f, 796f)
                quadTo(634f, 808f, 655.5f, 825.5f)
                quadTo(677f, 843f, 677f, 860f)
                quadTo(677f, 868f, 671.5f, 874f)
                quadTo(666f, 880f, 658f, 880f)
                lineTo(302f, 880f)
                close()
            }
        }.build()
        return _ChairCounter!!
    }

@Suppress("ObjectPropertyName")
private var _ChairCounter: ImageVector? = null

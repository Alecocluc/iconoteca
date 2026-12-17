package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ChefHat: ImageVector
    get() {
        if (_ChefHat != null) {
            return _ChefHat!!
        }
        _ChefHat = ImageVector.Builder(
            name = "ChefHat",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(370f, 551f)
                lineTo(430f, 551f)
                lineTo(430f, 368f)
                lineTo(370f, 368f)
                lineTo(370f, 551f)
                close()
                moveTo(210f, 680f)
                lineTo(210f, 501f)
                quadTo(161f, 477f, 130.5f, 432f)
                quadTo(100f, 387f, 100f, 333f)
                quadTo(100f, 261f, 150.5f, 210.5f)
                quadTo(201f, 160f, 273f, 160f)
                quadTo(285f, 160f, 296.5f, 161.5f)
                quadTo(308f, 163f, 319f, 166f)
                lineTo(327f, 168f)
                lineTo(331f, 161f)
                quadTo(354f, 121f, 394f, 100.5f)
                quadTo(434f, 80f, 480f, 80f)
                quadTo(526f, 80f, 566f, 100.5f)
                quadTo(606f, 121f, 629f, 161f)
                lineTo(633f, 168f)
                lineTo(641f, 166f)
                quadTo(652f, 163f, 663.5f, 161.5f)
                quadTo(675f, 160f, 687f, 160f)
                quadTo(759f, 160f, 809.5f, 210.5f)
                quadTo(860f, 261f, 860f, 333f)
                quadTo(860f, 387f, 829.5f, 432f)
                quadTo(799f, 477f, 750f, 501f)
                lineTo(750f, 680f)
                lineTo(210f, 680f)
                close()
                moveTo(530f, 551f)
                lineTo(590f, 551f)
                lineTo(590f, 368f)
                lineTo(530f, 368f)
                lineTo(530f, 551f)
                close()
                moveTo(210f, 880f)
                lineTo(210f, 740f)
                lineTo(750f, 740f)
                lineTo(750f, 880f)
                lineTo(210f, 880f)
                close()
            }
        }.build()
        return _ChefHat!!
    }

@Suppress("ObjectPropertyName")
private var _ChefHat: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LinkedServices: ImageVector
    get() {
        if (_LinkedServices != null) {
            return _LinkedServices!!
        }
        _LinkedServices = ImageVector.Builder(
            name = "LinkedServices",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(767f, 346f)
                quadTo(711f, 346f, 669.5f, 311f)
                quadTo(628f, 276f, 617f, 223f)
                lineTo(342f, 223f)
                quadTo(333f, 268f, 300.5f, 300.5f)
                quadTo(268f, 333f, 223f, 342f)
                lineTo(223f, 617f)
                quadTo(276f, 628f, 311f, 669.5f)
                quadTo(346f, 711f, 346f, 767f)
                quadTo(346f, 831f, 301f, 875.5f)
                quadTo(256f, 920f, 193f, 920f)
                quadTo(129f, 920f, 84.5f, 875.5f)
                quadTo(40f, 831f, 40f, 767f)
                quadTo(40f, 711f, 75f, 669.5f)
                quadTo(110f, 628f, 163f, 617f)
                lineTo(163f, 342f)
                quadTo(110f, 331f, 75f, 290f)
                quadTo(40f, 249f, 40f, 192f)
                quadTo(40f, 129f, 84.5f, 84.5f)
                quadTo(129f, 40f, 192f, 40f)
                quadTo(249f, 40f, 290f, 75f)
                quadTo(331f, 110f, 342f, 163f)
                lineTo(617f, 163f)
                quadTo(628f, 110f, 669.5f, 75f)
                quadTo(711f, 40f, 767f, 40f)
                quadTo(831f, 40f, 875.5f, 84.5f)
                quadTo(920f, 129f, 920f, 193f)
                quadTo(920f, 256f, 875.5f, 301f)
                quadTo(831f, 346f, 767f, 346f)
                close()
                moveTo(768f, 920f)
                quadTo(704f, 920f, 659f, 875.5f)
                quadTo(614f, 831f, 614f, 768f)
                quadTo(614f, 704f, 659f, 659f)
                quadTo(704f, 614f, 768f, 614f)
                quadTo(831f, 614f, 875.5f, 659f)
                quadTo(920f, 704f, 920f, 768f)
                quadTo(920f, 831f, 875.5f, 875.5f)
                quadTo(831f, 920f, 768f, 920f)
                close()
            }
        }.build()
        return _LinkedServices!!
    }

@Suppress("ObjectPropertyName")
private var _LinkedServices: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FormatStrikethrough: ImageVector
    get() {
        if (_FormatStrikethrough != null) {
            return _FormatStrikethrough!!
        }
        _FormatStrikethrough = ImageVector.Builder(
            name = "FormatStrikethrough",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(110f, 550f)
                quadTo(97.25f, 550f, 88.63f, 541.32f)
                quadTo(80f, 532.65f, 80f, 519.82f)
                quadTo(80f, 507f, 88.63f, 498.5f)
                quadTo(97.25f, 490f, 110f, 490f)
                lineTo(850f, 490f)
                quadTo(862.75f, 490f, 871.38f, 498.68f)
                quadTo(880f, 507.35f, 880f, 520.18f)
                quadTo(880f, 533f, 871.38f, 541.5f)
                quadTo(862.75f, 550f, 850f, 550f)
                lineTo(110f, 550f)
                close()
                moveTo(430f, 430f)
                lineTo(430f, 260f)
                lineTo(250f, 260f)
                quadTo(229.17f, 260f, 214.58f, 245.38f)
                quadTo(200f, 230.76f, 200f, 209.88f)
                quadTo(200f, 189f, 214.58f, 174.5f)
                quadTo(229.17f, 160f, 250f, 160f)
                lineTo(710f, 160f)
                quadTo(730.83f, 160f, 745.42f, 174.62f)
                quadTo(760f, 189.24f, 760f, 210.12f)
                quadTo(760f, 231f, 745.42f, 245.5f)
                quadTo(730.83f, 260f, 710f, 260f)
                lineTo(530f, 260f)
                lineTo(530f, 430f)
                lineTo(430f, 430f)
                close()
                moveTo(430f, 610f)
                lineTo(530f, 610f)
                lineTo(530f, 750f)
                quadTo(530f, 770.83f, 515.38f, 785.42f)
                quadTo(500.76f, 800f, 479.88f, 800f)
                quadTo(459f, 800f, 444.5f, 785.42f)
                quadTo(430f, 770.83f, 430f, 750f)
                lineTo(430f, 610f)
                close()
            }
        }.build()
        return _FormatStrikethrough!!
    }

@Suppress("ObjectPropertyName")
private var _FormatStrikethrough: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.EarbudLeft: ImageVector
    get() {
        if (_EarbudLeft != null) {
            return _EarbudLeft!!
        }
        _EarbudLeft = ImageVector.Builder(
            name = "EarbudLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(303f, 880f)
                quadTo(279f, 880f, 261f, 862f)
                quadTo(243f, 844f, 243f, 820f)
                lineTo(243f, 469f)
                lineTo(180f, 469f)
                quadTo(156f, 469f, 138f, 451f)
                quadTo(120f, 433f, 120f, 409f)
                lineTo(120f, 220f)
                quadTo(120f, 196f, 138f, 178f)
                quadTo(156f, 160f, 180f, 160f)
                lineTo(444f, 160f)
                quadTo(457f, 160f, 465.5f, 168.5f)
                quadTo(474f, 177f, 474f, 190f)
                lineTo(474f, 820f)
                quadTo(474f, 844f, 456f, 862f)
                quadTo(438f, 880f, 414f, 880f)
                lineTo(303f, 880f)
                close()
                moveTo(771f, 482f)
                quadTo(702f, 551f, 604f, 551f)
                quadTo(591f, 551f, 582.5f, 542.5f)
                quadTo(574f, 534f, 574f, 521f)
                lineTo(574f, 110f)
                quadTo(574f, 97f, 582.5f, 88.5f)
                quadTo(591f, 80f, 604f, 80f)
                quadTo(702f, 80f, 771f, 148.5f)
                quadTo(840f, 217f, 840f, 315f)
                quadTo(840f, 413f, 771f, 482f)
                close()
            }
        }.build()
        return _EarbudLeft!!
    }

@Suppress("ObjectPropertyName")
private var _EarbudLeft: ImageVector? = null

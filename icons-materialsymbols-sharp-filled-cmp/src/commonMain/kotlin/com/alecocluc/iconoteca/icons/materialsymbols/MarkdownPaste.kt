package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.MarkdownPaste: ImageVector
    get() {
        if (_MarkdownPaste != null) {
            return _MarkdownPaste!!
        }
        _MarkdownPaste = ImageVector.Builder(
            name = "MarkdownPaste",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(500f, 840f)
                lineTo(500f, 500f)
                lineTo(880f, 500f)
                lineTo(880f, 840f)
                lineTo(820f, 840f)
                lineTo(820f, 560f)
                lineTo(720f, 560f)
                lineTo(720f, 760f)
                lineTo(660f, 760f)
                lineTo(660f, 560f)
                lineTo(560f, 560f)
                lineTo(560f, 840f)
                lineTo(500f, 840f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(382f, 120f)
                quadTo(389f, 85f, 416.5f, 62.5f)
                quadTo(444f, 40f, 480f, 40f)
                quadTo(516f, 40f, 543.5f, 62.5f)
                quadTo(571f, 85f, 578f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 440f)
                lineTo(780f, 440f)
                lineTo(780f, 180f)
                lineTo(720f, 180f)
                lineTo(720f, 270f)
                lineTo(240f, 270f)
                lineTo(240f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(440f, 780f)
                lineTo(440f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(508.5f, 168.5f)
                quadTo(520f, 157f, 520f, 140f)
                quadTo(520f, 123f, 508.5f, 111.5f)
                quadTo(497f, 100f, 480f, 100f)
                quadTo(463f, 100f, 451.5f, 111.5f)
                quadTo(440f, 123f, 440f, 140f)
                quadTo(440f, 157f, 451.5f, 168.5f)
                quadTo(463f, 180f, 480f, 180f)
                quadTo(497f, 180f, 508.5f, 168.5f)
                close()
            }
        }.build()
        return _MarkdownPaste!!
    }

@Suppress("ObjectPropertyName")
private var _MarkdownPaste: ImageVector? = null

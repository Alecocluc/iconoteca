package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Stadium: ImageVector
    get() {
        if (_Stadium != null) {
            return _Stadium!!
        }
        _Stadium = ImageVector.Builder(
            name = "Stadium",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(158f, 261f)
                lineTo(158f, 117f)
                lineTo(302f, 189f)
                lineTo(158f, 261f)
                close()
                moveTo(698f, 261f)
                lineTo(698f, 117f)
                lineTo(842f, 189f)
                lineTo(698f, 261f)
                close()
                moveTo(446f, 225f)
                lineTo(446f, 81f)
                lineTo(590f, 153f)
                lineTo(446f, 225f)
                close()
                moveTo(370f, 876f)
                quadTo(316f, 872f, 264f, 862f)
                quadTo(212f, 852f, 171f, 837f)
                quadTo(130f, 822f, 105f, 802.5f)
                quadTo(80f, 783f, 80f, 760f)
                lineTo(80f, 400f)
                quadTo(80f, 375f, 111.5f, 353.5f)
                quadTo(143f, 332f, 197f, 315.5f)
                quadTo(251f, 299f, 324f, 289.5f)
                quadTo(397f, 280f, 480f, 280f)
                quadTo(563f, 280f, 636f, 289.5f)
                quadTo(709f, 299f, 763f, 315.5f)
                quadTo(817f, 332f, 848.5f, 353.5f)
                quadTo(880f, 375f, 880f, 400f)
                lineTo(880f, 760f)
                quadTo(880f, 783f, 855f, 802.5f)
                quadTo(830f, 822f, 789f, 837f)
                quadTo(748f, 852f, 696f, 862f)
                quadTo(644f, 872f, 590f, 876f)
                lineTo(590f, 680f)
                lineTo(370f, 680f)
                lineTo(370f, 876f)
                close()
                moveTo(480f, 460f)
                quadTo(577f, 460f, 652.5f, 445.5f)
                quadTo(728f, 431f, 800f, 402f)
                quadTo(777f, 378f, 692.5f, 359f)
                quadTo(608f, 340f, 480f, 340f)
                quadTo(352f, 340f, 267.5f, 359f)
                quadTo(183f, 378f, 160f, 402f)
                quadTo(232f, 431f, 307.5f, 445.5f)
                quadTo(383f, 460f, 480f, 460f)
                close()
            }
        }.build()
        return _Stadium!!
    }

@Suppress("ObjectPropertyName")
private var _Stadium: ImageVector? = null

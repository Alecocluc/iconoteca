package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.StockMedia: ImageVector
    get() {
        if (_StockMedia != null) {
            return _StockMedia!!
        }
        _StockMedia = ImageVector.Builder(
            name = "StockMedia",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 600f)
                quadTo(116f, 600f, 98f, 582f)
                quadTo(80f, 564f, 80f, 540f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(540f, 80f)
                quadTo(564f, 80f, 582f, 98f)
                quadTo(600f, 116f, 600f, 140f)
                lineTo(600f, 540f)
                quadTo(600f, 564f, 582f, 582f)
                quadTo(564f, 600f, 540f, 600f)
                lineTo(140f, 600f)
                close()
                moveTo(140f, 540f)
                lineTo(540f, 540f)
                lineTo(540f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 540f)
                close()
                moveTo(321f, 460f)
                lineTo(270f, 397f)
                quadTo(267.69f, 394f, 263.85f, 394f)
                quadTo(260f, 394f, 258f, 397f)
                lineTo(207f, 468f)
                quadTo(204f, 472f, 206.25f, 476f)
                quadTo(208.5f, 480f, 213f, 480f)
                lineTo(466f, 480f)
                quadTo(470.5f, 480f, 472.75f, 476f)
                quadTo(475f, 472f, 472f, 468f)
                lineTo(399f, 371f)
                quadTo(396.69f, 368f, 392.85f, 368f)
                quadTo(389f, 368f, 387f, 371f)
                lineTo(321f, 460f)
                close()
                moveTo(612f, 847.88f)
                quadTo(580f, 815.76f, 580f, 769.88f)
                quadTo(580f, 724f, 612.08f, 692f)
                quadTo(644.17f, 660f, 690f, 660f)
                quadTo(704.3f, 660f, 716.65f, 663f)
                quadTo(729f, 666f, 740f, 672f)
                lineTo(740f, 490f)
                quadTo(740f, 477.25f, 748.63f, 468.62f)
                quadTo(757.25f, 460f, 770f, 460f)
                lineTo(850f, 460f)
                quadTo(862.75f, 460f, 871.38f, 468.68f)
                quadTo(880f, 477.35f, 880f, 490.18f)
                quadTo(880f, 503f, 871.38f, 511.5f)
                quadTo(862.75f, 520f, 850f, 520f)
                lineTo(800f, 520f)
                lineTo(800f, 770f)
                quadTo(800f, 815.83f, 767.88f, 847.92f)
                quadTo(735.76f, 880f, 689.88f, 880f)
                quadTo(644f, 880f, 612f, 847.88f)
                close()
                moveTo(140f, 540f)
                lineTo(140f, 140f)
                lineTo(140f, 540f)
                close()
            }
        }.build()
        return _StockMedia!!
    }

@Suppress("ObjectPropertyName")
private var _StockMedia: ImageVector? = null

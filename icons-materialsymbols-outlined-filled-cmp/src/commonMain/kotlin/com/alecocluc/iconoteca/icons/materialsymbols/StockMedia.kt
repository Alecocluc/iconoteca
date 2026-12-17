package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.StockMedia: ImageVector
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
                moveTo(321f, 460f)
                lineTo(264f, 389f)
                lineTo(199f, 480f)
                lineTo(482f, 480f)
                lineTo(393f, 363f)
                lineTo(321f, 460f)
                close()
                moveTo(612f, 848f)
                quadTo(580f, 816f, 580f, 770f)
                quadTo(580f, 724f, 612f, 692f)
                quadTo(644f, 660f, 690f, 660f)
                quadTo(704f, 660f, 716.5f, 663f)
                quadTo(729f, 666f, 740f, 672f)
                lineTo(740f, 460f)
                lineTo(880f, 460f)
                lineTo(880f, 520f)
                lineTo(800f, 520f)
                lineTo(800f, 770f)
                quadTo(800f, 816f, 768f, 848f)
                quadTo(736f, 880f, 690f, 880f)
                quadTo(644f, 880f, 612f, 848f)
                close()
            }
        }.build()
        return _StockMedia!!
    }

@Suppress("ObjectPropertyName")
private var _StockMedia: ImageVector? = null

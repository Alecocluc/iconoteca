package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Map: ImageVector
    get() {
        if (_Map != null) {
            return _Map!!
        }
        _Map = ImageVector.Builder(
            name = "Map",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(592f, 833f)
                lineTo(349f, 747f)
                lineTo(161f, 822f)
                quadTo(153f, 825f, 146f, 823.5f)
                quadTo(139f, 822f, 133f, 818f)
                quadTo(127f, 814f, 123.5f, 808f)
                quadTo(120f, 802f, 120f, 794f)
                lineTo(120f, 229f)
                quadTo(120f, 216f, 127.5f, 206f)
                quadTo(135f, 196f, 147f, 191f)
                lineTo(329f, 127f)
                quadTo(334f, 125f, 339f, 124.5f)
                quadTo(344f, 124f, 349f, 124f)
                quadTo(354f, 124f, 359f, 124.5f)
                quadTo(364f, 125f, 369f, 127f)
                lineTo(612f, 212f)
                lineTo(799f, 137f)
                quadTo(807f, 134f, 814f, 135f)
                quadTo(821f, 136f, 827f, 140f)
                quadTo(833f, 144f, 836.5f, 150.5f)
                quadTo(840f, 157f, 840f, 165f)
                lineTo(840f, 737f)
                quadTo(840f, 748f, 832.5f, 756f)
                quadTo(825f, 764f, 814f, 768f)
                lineTo(632f, 833f)
                quadTo(627f, 835f, 622f, 835.5f)
                quadTo(617f, 836f, 612f, 836f)
                quadTo(607f, 836f, 602f, 835.5f)
                quadTo(597f, 835f, 592f, 833f)
                close()
                moveTo(578f, 765f)
                lineTo(578f, 260f)
                lineTo(382f, 194f)
                lineTo(382f, 699f)
                lineTo(578f, 765f)
                close()
                moveTo(638f, 765f)
                lineTo(780f, 718f)
                lineTo(780f, 206f)
                lineTo(638f, 260f)
                lineTo(638f, 765f)
                close()
                moveTo(180f, 753f)
                lineTo(322f, 699f)
                lineTo(322f, 194f)
                lineTo(180f, 241f)
                lineTo(180f, 753f)
                close()
                moveTo(638f, 260f)
                lineTo(638f, 765f)
                lineTo(638f, 260f)
                close()
                moveTo(322f, 194f)
                lineTo(322f, 699f)
                lineTo(322f, 194f)
                close()
            }
        }.build()
        return _Map!!
    }

@Suppress("ObjectPropertyName")
private var _Map: ImageVector? = null

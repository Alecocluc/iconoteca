package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Map: ImageVector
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
                moveTo(612f, 840f)
                lineTo(349f, 747f)
                lineTo(170f, 818f)
                quadTo(153f, 827f, 136.5f, 817f)
                quadTo(120f, 807f, 120f, 787f)
                lineTo(120f, 229f)
                quadTo(120f, 216f, 127.5f, 206f)
                quadTo(135f, 196f, 147f, 191f)
                lineTo(349f, 120f)
                lineTo(612f, 212f)
                lineTo(790f, 141f)
                quadTo(807f, 133f, 823.5f, 142.5f)
                quadTo(840f, 152f, 840f, 172f)
                lineTo(840f, 737f)
                quadTo(840f, 748f, 832.5f, 756f)
                quadTo(825f, 764f, 814f, 768f)
                lineTo(612f, 840f)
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

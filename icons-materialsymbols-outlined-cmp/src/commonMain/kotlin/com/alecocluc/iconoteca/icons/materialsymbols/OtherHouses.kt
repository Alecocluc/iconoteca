package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.OtherHouses: ImageVector
    get() {
        if (_OtherHouses != null) {
            return _OtherHouses!!
        }
        _OtherHouses = ImageVector.Builder(
            name = "OtherHouses",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 840f)
                lineTo(160f, 439f)
                lineTo(76f, 503f)
                lineTo(40f, 455f)
                lineTo(480f, 120f)
                lineTo(920f, 456f)
                lineTo(884f, 503f)
                lineTo(800f, 439f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(220f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 393f)
                lineTo(480f, 195f)
                lineTo(220f, 393f)
                lineTo(220f, 780f)
                close()
                moveTo(220f, 780f)
                lineTo(740f, 780f)
                lineTo(220f, 780f)
                close()
                moveTo(320f, 600f)
                quadTo(303f, 600f, 291.5f, 588.5f)
                quadTo(280f, 577f, 280f, 560f)
                quadTo(280f, 543f, 291.5f, 531.5f)
                quadTo(303f, 520f, 320f, 520f)
                quadTo(337f, 520f, 348.5f, 531.5f)
                quadTo(360f, 543f, 360f, 560f)
                quadTo(360f, 577f, 348.5f, 588.5f)
                quadTo(337f, 600f, 320f, 600f)
                close()
                moveTo(480f, 600f)
                quadTo(463f, 600f, 451.5f, 588.5f)
                quadTo(440f, 577f, 440f, 560f)
                quadTo(440f, 543f, 451.5f, 531.5f)
                quadTo(463f, 520f, 480f, 520f)
                quadTo(497f, 520f, 508.5f, 531.5f)
                quadTo(520f, 543f, 520f, 560f)
                quadTo(520f, 577f, 508.5f, 588.5f)
                quadTo(497f, 600f, 480f, 600f)
                close()
                moveTo(640f, 600f)
                quadTo(623f, 600f, 611.5f, 588.5f)
                quadTo(600f, 577f, 600f, 560f)
                quadTo(600f, 543f, 611.5f, 531.5f)
                quadTo(623f, 520f, 640f, 520f)
                quadTo(657f, 520f, 668.5f, 531.5f)
                quadTo(680f, 543f, 680f, 560f)
                quadTo(680f, 577f, 668.5f, 588.5f)
                quadTo(657f, 600f, 640f, 600f)
                close()
            }
        }.build()
        return _OtherHouses!!
    }

@Suppress("ObjectPropertyName")
private var _OtherHouses: ImageVector? = null

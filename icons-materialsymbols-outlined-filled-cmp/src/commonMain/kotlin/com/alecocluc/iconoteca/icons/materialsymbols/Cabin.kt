package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Cabin: ImageVector
    get() {
        if (_Cabin != null) {
            return _Cabin!!
        }
        _Cabin = ImageVector.Builder(
            name = "Cabin",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 680f)
                lineTo(220f, 680f)
                lineTo(220f, 780f)
                close()
                moveTo(220f, 620f)
                lineTo(740f, 620f)
                lineTo(740f, 520f)
                lineTo(220f, 520f)
                lineTo(220f, 620f)
                close()
                moveTo(220f, 460f)
                lineTo(740f, 460f)
                lineTo(740f, 393f)
                lineTo(697f, 360f)
                lineTo(264f, 360f)
                lineTo(220f, 393f)
                lineTo(220f, 460f)
                close()
                moveTo(343f, 300f)
                lineTo(618f, 300f)
                lineTo(480f, 195f)
                lineTo(343f, 300f)
                close()
                moveTo(160f, 840f)
                lineTo(160f, 439f)
                lineTo(76f, 503f)
                lineTo(40f, 455f)
                lineTo(160f, 364f)
                lineTo(160f, 240f)
                lineTo(220f, 240f)
                lineTo(220f, 318f)
                lineTo(480f, 120f)
                lineTo(920f, 456f)
                lineTo(884f, 503f)
                lineTo(800f, 439f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(160f, 200f)
                quadTo(160f, 154f, 192.5f, 122f)
                quadTo(225f, 90f, 270f, 90f)
                quadTo(291f, 90f, 305.5f, 75f)
                quadTo(320f, 60f, 320f, 40f)
                lineTo(380f, 40f)
                quadTo(380f, 85f, 348f, 117.5f)
                quadTo(316f, 150f, 270f, 150f)
                quadTo(250f, 150f, 235f, 164.5f)
                quadTo(220f, 179f, 220f, 200f)
                lineTo(160f, 200f)
                close()
            }
        }.build()
        return _Cabin!!
    }

@Suppress("ObjectPropertyName")
private var _Cabin: ImageVector? = null

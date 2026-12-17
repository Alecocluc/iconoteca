package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Cottage: ImageVector
    get() {
        if (_Cottage != null) {
            return _Cottage!!
        }
        _Cottage = ImageVector.Builder(
            name = "Cottage",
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
                lineTo(160f, 364f)
                lineTo(160f, 250f)
                lineTo(220f, 250f)
                lineTo(220f, 318f)
                lineTo(480f, 120f)
                lineTo(920f, 456f)
                lineTo(884f, 503f)
                lineTo(800f, 439f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(220f, 780f)
                lineTo(450f, 780f)
                lineTo(450f, 620f)
                lineTo(510f, 620f)
                lineTo(510f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 393f)
                lineTo(480f, 195f)
                lineTo(220f, 393f)
                lineTo(220f, 780f)
                close()
                moveTo(160f, 200f)
                quadTo(160f, 154f, 192.5f, 122f)
                quadTo(225f, 90f, 270f, 90f)
                quadTo(291.25f, 90f, 305.63f, 75f)
                quadTo(320f, 60f, 320f, 40f)
                lineTo(380f, 40f)
                quadTo(380f, 85f, 347.92f, 117.5f)
                quadTo(315.83f, 150f, 270f, 150f)
                quadTo(250f, 150f, 235f, 164.37f)
                quadTo(220f, 178.75f, 220f, 200f)
                lineTo(160f, 200f)
                close()
                moveTo(220f, 780f)
                lineTo(740f, 780f)
                lineTo(220f, 780f)
                close()
            }
        }.build()
        return _Cottage!!
    }

@Suppress("ObjectPropertyName")
private var _Cottage: ImageVector? = null

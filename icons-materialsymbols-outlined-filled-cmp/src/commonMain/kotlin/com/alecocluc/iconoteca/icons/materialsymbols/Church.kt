package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Church: ImageVector
    get() {
        if (_Church != null) {
            return _Church!!
        }
        _Church = ImageVector.Builder(
            name = "Church",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 571f)
                lineTo(245f, 498f)
                lineTo(245f, 367f)
                lineTo(450f, 262f)
                lineTo(450f, 180f)
                lineTo(370f, 180f)
                lineTo(370f, 120f)
                lineTo(450f, 120f)
                lineTo(450f, 40f)
                lineTo(510f, 40f)
                lineTo(510f, 120f)
                lineTo(590f, 120f)
                lineTo(590f, 180f)
                lineTo(510f, 180f)
                lineTo(510f, 262f)
                lineTo(715f, 367f)
                lineTo(715f, 498f)
                lineTo(880f, 571f)
                lineTo(880f, 880f)
                lineTo(560f, 880f)
                lineTo(560f, 750f)
                quadTo(560f, 718f, 536f, 694f)
                quadTo(512f, 670f, 480f, 670f)
                quadTo(448f, 670f, 424f, 694f)
                quadTo(400f, 718f, 400f, 750f)
                lineTo(400f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(519f, 519f)
                quadTo(535f, 503f, 535f, 480f)
                quadTo(535f, 457f, 519f, 441f)
                quadTo(503f, 425f, 480f, 425f)
                quadTo(457f, 425f, 441f, 441f)
                quadTo(425f, 457f, 425f, 480f)
                quadTo(425f, 503f, 441f, 519f)
                quadTo(457f, 535f, 480f, 535f)
                quadTo(503f, 535f, 519f, 519f)
                close()
            }
        }.build()
        return _Church!!
    }

@Suppress("ObjectPropertyName")
private var _Church: ImageVector? = null

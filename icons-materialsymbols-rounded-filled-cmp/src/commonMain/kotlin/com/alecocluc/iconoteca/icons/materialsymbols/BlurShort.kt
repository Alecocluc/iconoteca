package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BlurShort: ImageVector
    get() {
        if (_BlurShort != null) {
            return _BlurShort!!
        }
        _BlurShort = ImageVector.Builder(
            name = "BlurShort",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(699f, 579.24f)
                quadTo(740f, 538.47f, 740f, 480.24f)
                quadTo(740f, 422f, 699.24f, 381f)
                quadTo(658.47f, 340f, 600.24f, 340f)
                quadTo(542f, 340f, 501f, 380.76f)
                quadTo(460f, 421.53f, 460f, 479.76f)
                quadTo(460f, 538f, 500.76f, 579f)
                quadTo(541.53f, 620f, 599.76f, 620f)
                quadTo(658f, 620f, 699f, 579.24f)
                close()
                moveTo(600f, 680f)
                quadTo(526.42f, 680f, 470.21f, 631.5f)
                quadTo(414f, 583f, 402f, 510f)
                lineTo(270f, 510f)
                quadTo(257.25f, 510f, 248.63f, 501.32f)
                quadTo(240f, 492.65f, 240f, 479.82f)
                quadTo(240f, 467f, 248.63f, 458.5f)
                quadTo(257.25f, 450f, 270f, 450f)
                lineTo(402f, 450f)
                quadTo(406f, 418f, 420f, 390f)
                quadTo(434f, 362f, 457f, 340f)
                lineTo(190f, 340f)
                quadTo(177.25f, 340f, 168.63f, 331.32f)
                quadTo(160f, 322.65f, 160f, 309.82f)
                quadTo(160f, 297f, 168.63f, 288.5f)
                quadTo(177.25f, 280f, 190f, 280f)
                lineTo(600f, 280f)
                quadTo(683f, 280f, 741.5f, 338.5f)
                quadTo(800f, 397f, 800f, 480f)
                quadTo(800f, 563f, 741.5f, 621.5f)
                quadTo(683f, 680f, 600f, 680f)
                close()
            }
        }.build()
        return _BlurShort!!
    }

@Suppress("ObjectPropertyName")
private var _BlurShort: ImageVector? = null

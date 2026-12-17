package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.BlurShort: ImageVector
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
                moveTo(699f, 579f)
                quadTo(740f, 538f, 740f, 480f)
                quadTo(740f, 422f, 699f, 381f)
                quadTo(658f, 340f, 600f, 340f)
                quadTo(542f, 340f, 501f, 381f)
                quadTo(460f, 422f, 460f, 480f)
                quadTo(460f, 538f, 501f, 579f)
                quadTo(542f, 620f, 600f, 620f)
                quadTo(658f, 620f, 699f, 579f)
                close()
                moveTo(600f, 680f)
                quadTo(526f, 680f, 470f, 631.5f)
                quadTo(414f, 583f, 402f, 510f)
                lineTo(240f, 510f)
                lineTo(240f, 450f)
                lineTo(402f, 450f)
                quadTo(406f, 418f, 420f, 390f)
                quadTo(434f, 362f, 457f, 340f)
                lineTo(160f, 340f)
                lineTo(160f, 280f)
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

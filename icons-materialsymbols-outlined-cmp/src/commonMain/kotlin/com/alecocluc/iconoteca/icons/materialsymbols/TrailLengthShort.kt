package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TrailLengthShort: ImageVector
    get() {
        if (_TrailLengthShort != null) {
            return _TrailLengthShort!!
        }
        _TrailLengthShort = ImageVector.Builder(
            name = "TrailLengthShort",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(600f, 680f)
                quadTo(527f, 680f, 471f, 633.5f)
                quadTo(415f, 587f, 402f, 510f)
                lineTo(160f, 510f)
                lineTo(160f, 450f)
                lineTo(402.04f, 450f)
                quadTo(407f, 418f, 422f, 388.5f)
                quadTo(437f, 359f, 459f, 340f)
                lineTo(240f, 340f)
                lineTo(240f, 280f)
                lineTo(600f, 280f)
                quadTo(683f, 280f, 741.5f, 338.5f)
                quadTo(800f, 397f, 800f, 480f)
                quadTo(800f, 563f, 741.5f, 621.5f)
                quadTo(683f, 680f, 600f, 680f)
                close()
                moveTo(599.76f, 620f)
                quadTo(658f, 620f, 699f, 579.24f)
                quadTo(740f, 538.47f, 740f, 480.24f)
                quadTo(740f, 422f, 699.24f, 381f)
                quadTo(658.47f, 340f, 600.24f, 340f)
                quadTo(542f, 340f, 501f, 380.76f)
                quadTo(460f, 421.53f, 460f, 479.76f)
                quadTo(460f, 538f, 500.76f, 579f)
                quadTo(541.53f, 620f, 599.76f, 620f)
                close()
                moveTo(280f, 680f)
                lineTo(280f, 620f)
                lineTo(400f, 620f)
                lineTo(400f, 680f)
                lineTo(280f, 680f)
                close()
                moveTo(600f, 480f)
                close()
            }
        }.build()
        return _TrailLengthShort!!
    }

@Suppress("ObjectPropertyName")
private var _TrailLengthShort: ImageVector? = null

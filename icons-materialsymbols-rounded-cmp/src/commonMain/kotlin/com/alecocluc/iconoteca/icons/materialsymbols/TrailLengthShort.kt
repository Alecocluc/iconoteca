package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.TrailLengthShort: ImageVector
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
                lineTo(190f, 510f)
                quadTo(177.25f, 510f, 168.63f, 501.32f)
                quadTo(160f, 492.65f, 160f, 479.82f)
                quadTo(160f, 467f, 168.63f, 458.5f)
                quadTo(177.25f, 450f, 190f, 450f)
                lineTo(401.81f, 450f)
                quadTo(407f, 418f, 422f, 388.5f)
                quadTo(437f, 359f, 459f, 340f)
                lineTo(270f, 340f)
                quadTo(257.25f, 340f, 248.63f, 331.32f)
                quadTo(240f, 322.65f, 240f, 309.82f)
                quadTo(240f, 297f, 248.63f, 288.5f)
                quadTo(257.25f, 280f, 270f, 280f)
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
                moveTo(310f, 680f)
                quadTo(297.25f, 680f, 288.63f, 671.32f)
                quadTo(280f, 662.65f, 280f, 649.82f)
                quadTo(280f, 637f, 288.63f, 628.5f)
                quadTo(297.25f, 620f, 310f, 620f)
                lineTo(370f, 620f)
                quadTo(382.75f, 620f, 391.38f, 628.68f)
                quadTo(400f, 637.35f, 400f, 650.18f)
                quadTo(400f, 663f, 391.38f, 671.5f)
                quadTo(382.75f, 680f, 370f, 680f)
                lineTo(310f, 680f)
                close()
                moveTo(600f, 480f)
                close()
            }
        }.build()
        return _TrailLengthShort!!
    }

@Suppress("ObjectPropertyName")
private var _TrailLengthShort: ImageVector? = null

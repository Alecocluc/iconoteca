package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.BlurMedium: ImageVector
    get() {
        if (_BlurMedium != null) {
            return _BlurMedium!!
        }
        _BlurMedium = ImageVector.Builder(
            name = "BlurMedium",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(280f, 680f)
                quadTo(267.25f, 680f, 258.63f, 671.32f)
                quadTo(250f, 662.65f, 250f, 649.82f)
                quadTo(250f, 637f, 258.63f, 628.5f)
                quadTo(267.25f, 620f, 280f, 620f)
                lineTo(457f, 620f)
                quadTo(433.97f, 597.14f, 419.98f, 569.57f)
                quadTo(406f, 542f, 402f, 510f)
                lineTo(210f, 510f)
                quadTo(197.25f, 510f, 188.63f, 501.32f)
                quadTo(180f, 492.65f, 180f, 479.82f)
                quadTo(180f, 467f, 188.63f, 458.5f)
                quadTo(197.25f, 450f, 210f, 450f)
                lineTo(401.79f, 450f)
                quadTo(407f, 418f, 421f, 390.5f)
                quadTo(435f, 363f, 457f, 340f)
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
                lineTo(280f, 680f)
                close()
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
                moveTo(189.82f, 680f)
                quadTo(177f, 680f, 168.5f, 671.32f)
                quadTo(160f, 662.65f, 160f, 649.82f)
                quadTo(160f, 637f, 168.68f, 628.5f)
                quadTo(177.35f, 620f, 190.18f, 620f)
                quadTo(203f, 620f, 211.5f, 628.68f)
                quadTo(220f, 637.35f, 220f, 650.18f)
                quadTo(220f, 663f, 211.32f, 671.5f)
                quadTo(202.65f, 680f, 189.82f, 680f)
                close()
            }
        }.build()
        return _BlurMedium!!
    }

@Suppress("ObjectPropertyName")
private var _BlurMedium: ImageVector? = null

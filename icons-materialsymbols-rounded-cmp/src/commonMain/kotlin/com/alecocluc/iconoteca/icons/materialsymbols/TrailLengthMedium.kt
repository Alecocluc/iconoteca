package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.TrailLengthMedium: ImageVector
    get() {
        if (_TrailLengthMedium != null) {
            return _TrailLengthMedium!!
        }
        _TrailLengthMedium = ImageVector.Builder(
            name = "TrailLengthMedium",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(305f, 680f)
                quadTo(292.25f, 680f, 283.63f, 671.32f)
                quadTo(275f, 662.65f, 275f, 649.82f)
                quadTo(275f, 637f, 283.63f, 628.5f)
                quadTo(292.25f, 620f, 305f, 620f)
                lineTo(498f, 620f)
                quadTo(477f, 599f, 462f, 570.5f)
                quadTo(447f, 542f, 441.81f, 510f)
                lineTo(230f, 510f)
                quadTo(217.25f, 510f, 208.63f, 501.32f)
                quadTo(200f, 492.65f, 200f, 479.82f)
                quadTo(200f, 467f, 208.63f, 458.5f)
                quadTo(217.25f, 450f, 230f, 450f)
                lineTo(441.81f, 450f)
                quadTo(447f, 421f, 461.5f, 390.5f)
                quadTo(476f, 360f, 498f, 340f)
                lineTo(310f, 340f)
                quadTo(297.25f, 340f, 288.63f, 331.32f)
                quadTo(280f, 322.65f, 280f, 309.82f)
                quadTo(280f, 297f, 288.63f, 288.5f)
                quadTo(297.25f, 280f, 310f, 280f)
                lineTo(640f, 280f)
                quadTo(723f, 280f, 781.5f, 338.5f)
                quadTo(840f, 397f, 840f, 480f)
                quadTo(840f, 563f, 781.5f, 621.5f)
                quadTo(723f, 680f, 640f, 680f)
                lineTo(305f, 680f)
                close()
                moveTo(639.76f, 620f)
                quadTo(698f, 620f, 739f, 579.24f)
                quadTo(780f, 538.47f, 780f, 480.24f)
                quadTo(780f, 422f, 739.24f, 381f)
                quadTo(698.47f, 340f, 640.24f, 340f)
                quadTo(582f, 340f, 541f, 380.76f)
                quadTo(500f, 421.53f, 500f, 479.76f)
                quadTo(500f, 538f, 540.76f, 579f)
                quadTo(581.53f, 620f, 639.76f, 620f)
                close()
                moveTo(150f, 680f)
                quadTo(137.25f, 680f, 128.63f, 671.32f)
                quadTo(120f, 662.65f, 120f, 649.82f)
                quadTo(120f, 637f, 128.63f, 628.5f)
                quadTo(137.25f, 620f, 150f, 620f)
                lineTo(215f, 620f)
                quadTo(227.75f, 620f, 236.38f, 628.68f)
                quadTo(245f, 637.35f, 245f, 650.18f)
                quadTo(245f, 663f, 236.38f, 671.5f)
                quadTo(227.75f, 680f, 215f, 680f)
                lineTo(150f, 680f)
                close()
                moveTo(640f, 480f)
                close()
            }
        }.build()
        return _TrailLengthMedium!!
    }

@Suppress("ObjectPropertyName")
private var _TrailLengthMedium: ImageVector? = null

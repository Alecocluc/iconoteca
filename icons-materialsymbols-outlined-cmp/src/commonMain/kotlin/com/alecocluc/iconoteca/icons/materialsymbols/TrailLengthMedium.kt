package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.TrailLengthMedium: ImageVector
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
                moveTo(275f, 680f)
                lineTo(275f, 620f)
                lineTo(498f, 620f)
                quadTo(477f, 599f, 462f, 570.5f)
                quadTo(447f, 542f, 442.04f, 510f)
                lineTo(200f, 510f)
                lineTo(200f, 450f)
                lineTo(442f, 450f)
                quadTo(447f, 421f, 461.5f, 390.5f)
                quadTo(476f, 360f, 498f, 340f)
                lineTo(280f, 340f)
                lineTo(280f, 280f)
                lineTo(640f, 280f)
                quadTo(723f, 280f, 781.5f, 338.5f)
                quadTo(840f, 397f, 840f, 480f)
                quadTo(840f, 563f, 781.5f, 621.5f)
                quadTo(723f, 680f, 640f, 680f)
                lineTo(275f, 680f)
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
                moveTo(120f, 680f)
                lineTo(120f, 620f)
                lineTo(245f, 620f)
                lineTo(245f, 680f)
                lineTo(120f, 680f)
                close()
                moveTo(640f, 480f)
                close()
            }
        }.build()
        return _TrailLengthMedium!!
    }

@Suppress("ObjectPropertyName")
private var _TrailLengthMedium: ImageVector? = null

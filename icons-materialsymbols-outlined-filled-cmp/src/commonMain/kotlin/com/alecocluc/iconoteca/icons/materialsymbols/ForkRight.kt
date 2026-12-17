package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ForkRight: ImageVector
    get() {
        if (_ForkRight != null) {
            return _ForkRight!!
        }
        _ForkRight = ImageVector.Builder(
            name = "ForkRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(372f, 840f)
                lineTo(372f, 234f)
                lineTo(282f, 324f)
                lineTo(240f, 282f)
                lineTo(402f, 120f)
                lineTo(564f, 282f)
                lineTo(522f, 324f)
                lineTo(432f, 234f)
                lineTo(432f, 554f)
                quadTo(462f, 521f, 503.5f, 500f)
                quadTo(545f, 479f, 607f, 479f)
                quadTo(623f, 479f, 645f, 482f)
                quadTo(667f, 485f, 686f, 490f)
                lineTo(596f, 400f)
                lineTo(638f, 358f)
                lineTo(800f, 520f)
                lineTo(638f, 682f)
                lineTo(596f, 640f)
                lineTo(686f, 550f)
                quadTo(670f, 545f, 648f, 542f)
                quadTo(626f, 539f, 603f, 539f)
                quadTo(546f, 539f, 498.5f, 573f)
                quadTo(451f, 607f, 432f, 670f)
                lineTo(432f, 840f)
                lineTo(372f, 840f)
                close()
            }
        }.build()
        return _ForkRight!!
    }

@Suppress("ObjectPropertyName")
private var _ForkRight: ImageVector? = null

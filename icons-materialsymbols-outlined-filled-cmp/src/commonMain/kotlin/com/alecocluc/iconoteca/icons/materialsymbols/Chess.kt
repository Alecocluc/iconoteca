package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Chess: ImageVector
    get() {
        if (_Chess != null) {
            return _Chess!!
        }
        _Chess = ImageVector.Builder(
            name = "Chess",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 880f)
                lineTo(120f, 700f)
                quadTo(120f, 675f, 137.5f, 657.5f)
                quadTo(155f, 640f, 180f, 640f)
                lineTo(252f, 640f)
                lineTo(276f, 470f)
                lineTo(170f, 470f)
                lineTo(170f, 410f)
                lineTo(790f, 410f)
                lineTo(790f, 470f)
                lineTo(684f, 470f)
                lineTo(708f, 640f)
                lineTo(780f, 640f)
                quadTo(805f, 640f, 822.5f, 657.5f)
                quadTo(840f, 675f, 840f, 700f)
                lineTo(840f, 880f)
                lineTo(120f, 880f)
                close()
                moveTo(260f, 350f)
                lineTo(200f, 80f)
                quadTo(231f, 110f, 268f, 126.5f)
                quadTo(305f, 143f, 343f, 143f)
                quadTo(380f, 143f, 414.5f, 127f)
                quadTo(449f, 111f, 480f, 80f)
                quadTo(511f, 111f, 545.5f, 127f)
                quadTo(580f, 143f, 617f, 143f)
                quadTo(654f, 143f, 691.5f, 126.5f)
                quadTo(729f, 110f, 760f, 80f)
                lineTo(700f, 350f)
                lineTo(260f, 350f)
                close()
            }
        }.build()
        return _Chess!!
    }

@Suppress("ObjectPropertyName")
private var _Chess: ImageVector? = null

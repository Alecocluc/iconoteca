package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Medication: ImageVector
    get() {
        if (_Medication != null) {
            return _Medication!!
        }
        _Medication = ImageVector.Builder(
            name = "Medication",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 580f)
                lineTo(440f, 652f)
                quadTo(440f, 669f, 451.74f, 680f)
                quadTo(463.47f, 691f, 480.24f, 691f)
                quadTo(497f, 691f, 508f, 679.33f)
                quadTo(519f, 667.67f, 519f, 651f)
                lineTo(519f, 580f)
                lineTo(593f, 580f)
                quadTo(609.67f, 580f, 621.33f, 568.26f)
                quadTo(633f, 556.53f, 633f, 539.76f)
                quadTo(633f, 523f, 621.33f, 511.5f)
                quadTo(609.67f, 500f, 593f, 500f)
                lineTo(519f, 500f)
                lineTo(519f, 428f)
                quadTo(519f, 411f, 508f, 400f)
                quadTo(497f, 389f, 480.24f, 389f)
                quadTo(463.47f, 389f, 451.74f, 400f)
                quadTo(440f, 411f, 440f, 428f)
                lineTo(440f, 500f)
                lineTo(367f, 500f)
                quadTo(350.33f, 500f, 338.67f, 511.74f)
                quadTo(327f, 523.47f, 327f, 540.24f)
                quadTo(327f, 557f, 338.67f, 568.5f)
                quadTo(350.33f, 580f, 367f, 580f)
                lineTo(440f, 580f)
                close()
                moveTo(260f, 840f)
                quadTo(235.25f, 840f, 217.63f, 822.37f)
                quadTo(200f, 804.75f, 200f, 780f)
                lineTo(200f, 301f)
                quadTo(200f, 276.25f, 217.63f, 258.62f)
                quadTo(235.25f, 241f, 260f, 241f)
                lineTo(700f, 241f)
                quadTo(724.75f, 241f, 742.38f, 258.62f)
                quadTo(760f, 276.25f, 760f, 301f)
                lineTo(760f, 780f)
                quadTo(760f, 804.75f, 742.38f, 822.37f)
                quadTo(724.75f, 840f, 700f, 840f)
                lineTo(260f, 840f)
                close()
                moveTo(260f, 780f)
                lineTo(700f, 780f)
                lineTo(700f, 301f)
                lineTo(260f, 301f)
                lineTo(260f, 780f)
                close()
                moveTo(270f, 180f)
                quadTo(257.25f, 180f, 248.63f, 171.32f)
                quadTo(240f, 162.65f, 240f, 149.82f)
                quadTo(240f, 137f, 248.63f, 128.5f)
                quadTo(257.25f, 120f, 270f, 120f)
                lineTo(691f, 120f)
                quadTo(703.75f, 120f, 712.38f, 128.68f)
                quadTo(721f, 137.35f, 721f, 150.18f)
                quadTo(721f, 163f, 712.38f, 171.5f)
                quadTo(703.75f, 180f, 691f, 180f)
                lineTo(270f, 180f)
                close()
                moveTo(260f, 301f)
                lineTo(260f, 780f)
                lineTo(260f, 301f)
                close()
            }
        }.build()
        return _Medication!!
    }

@Suppress("ObjectPropertyName")
private var _Medication: ImageVector? = null

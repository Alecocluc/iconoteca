package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Medication: ImageVector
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
                lineTo(440f, 660f)
                quadTo(440f, 676.67f, 451.74f, 688.33f)
                quadTo(463.47f, 700f, 480.24f, 700f)
                quadTo(497f, 700f, 508.5f, 688.33f)
                quadTo(520f, 676.67f, 520f, 660f)
                lineTo(520f, 580f)
                lineTo(600f, 580f)
                quadTo(616.67f, 580f, 628.33f, 568.26f)
                quadTo(640f, 556.53f, 640f, 539.76f)
                quadTo(640f, 523f, 628.33f, 511.5f)
                quadTo(616.67f, 500f, 600f, 500f)
                lineTo(520f, 500f)
                lineTo(520f, 420f)
                quadTo(520f, 403.33f, 508.26f, 391.67f)
                quadTo(496.53f, 380f, 479.76f, 380f)
                quadTo(463f, 380f, 451.5f, 391.67f)
                quadTo(440f, 403.33f, 440f, 420f)
                lineTo(440f, 500f)
                lineTo(360f, 500f)
                quadTo(343.33f, 500f, 331.67f, 511.74f)
                quadTo(320f, 523.47f, 320f, 540.24f)
                quadTo(320f, 557f, 331.67f, 568.5f)
                quadTo(343.33f, 580f, 360f, 580f)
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
                moveTo(270f, 180f)
                quadTo(257.25f, 180f, 248.63f, 171.32f)
                quadTo(240f, 162.65f, 240f, 149.82f)
                quadTo(240f, 137f, 248.63f, 128.5f)
                quadTo(257.25f, 120f, 270f, 120f)
                lineTo(690f, 120f)
                quadTo(702.75f, 120f, 711.38f, 128.68f)
                quadTo(720f, 137.35f, 720f, 150.18f)
                quadTo(720f, 163f, 711.38f, 171.5f)
                quadTo(702.75f, 180f, 690f, 180f)
                lineTo(270f, 180f)
                close()
            }
        }.build()
        return _Medication!!
    }

@Suppress("ObjectPropertyName")
private var _Medication: ImageVector? = null

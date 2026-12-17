package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Mindfulness: ImageVector
    get() {
        if (_Mindfulness != null) {
            return _Mindfulness!!
        }
        _Mindfulness = ImageVector.Builder(
            name = "Mindfulness",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 550f)
                lineTo(510f, 550f)
                lineTo(510f, 290f)
                lineTo(450f, 290f)
                lineTo(450f, 550f)
                close()
                moveTo(570f, 490f)
                lineTo(630f, 490f)
                lineTo(630f, 330f)
                lineTo(570f, 330f)
                lineTo(570f, 490f)
                close()
                moveTo(330f, 470f)
                lineTo(390f, 470f)
                lineTo(390f, 330f)
                lineTo(330f, 330f)
                lineTo(330f, 470f)
                close()
                moveTo(240f, 880f)
                lineTo(240f, 708f)
                quadTo(183f, 656f, 151.5f, 586.5f)
                quadTo(120f, 517f, 120f, 440f)
                quadTo(120f, 290f, 225f, 185f)
                quadTo(330f, 80f, 480f, 80f)
                quadTo(605f, 80f, 701.5f, 153.5f)
                quadTo(798f, 227f, 827f, 345f)
                lineTo(882f, 563f)
                quadTo(886f, 577f, 877f, 588.5f)
                quadTo(868f, 600f, 853f, 600f)
                lineTo(760f, 600f)
                lineTo(760f, 740f)
                quadTo(760f, 764.75f, 742.38f, 782.37f)
                quadTo(724.75f, 800f, 700f, 800f)
                lineTo(600f, 800f)
                lineTo(600f, 880f)
                lineTo(540f, 880f)
                lineTo(540f, 740f)
                lineTo(700f, 740f)
                lineTo(700f, 540f)
                lineTo(814f, 540f)
                lineTo(769f, 360f)
                quadTo(745f, 263f, 664f, 201.5f)
                quadTo(583f, 140f, 480f, 140f)
                quadTo(355f, 140f, 267.5f, 226.5f)
                quadTo(180f, 313f, 180f, 437.54f)
                quadTo(180f, 501.96f, 206.32f, 559.93f)
                quadTo(232.65f, 617.91f, 281f, 663f)
                lineTo(300f, 681f)
                lineTo(300f, 880f)
                lineTo(240f, 880f)
                close()
                moveTo(497f, 510f)
                close()
            }
        }.build()
        return _Mindfulness!!
    }

@Suppress("ObjectPropertyName")
private var _Mindfulness: ImageVector? = null

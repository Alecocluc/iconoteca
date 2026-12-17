package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Fluid: ImageVector
    get() {
        if (_Fluid != null) {
            return _Fluid!!
        }
        _Fluid = ImageVector.Builder(
            name = "Fluid",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(520f, 920f)
                quadTo(491.13f, 920f, 470.56f, 899.44f)
                quadTo(450f, 878.87f, 450f, 850f)
                lineTo(450f, 758f)
                quadTo(344f, 747f, 272f, 668f)
                quadTo(200f, 589f, 200f, 480f)
                lineTo(200f, 100f)
                quadTo(200f, 75.25f, 217.63f, 57.62f)
                quadTo(235.25f, 40f, 260f, 40f)
                lineTo(700f, 40f)
                quadTo(724.75f, 40f, 742.38f, 57.62f)
                quadTo(760f, 75.25f, 760f, 100f)
                lineTo(760f, 480f)
                quadTo(760f, 589f, 688f, 668f)
                quadTo(616f, 747f, 510f, 758f)
                lineTo(510f, 860f)
                lineTo(730f, 860f)
                quadTo(742.75f, 860f, 751.38f, 868.68f)
                quadTo(760f, 877.35f, 760f, 890.18f)
                quadTo(760f, 903f, 751.38f, 911.5f)
                quadTo(742.75f, 920f, 730f, 920f)
                lineTo(520f, 920f)
                close()
                moveTo(560f, 530f)
                lineTo(694f, 530f)
                quadTo(697f, 518f, 698.5f, 505.5f)
                quadTo(700f, 493f, 700f, 480f)
                lineTo(700f, 430f)
                lineTo(550f, 430f)
                quadTo(537.25f, 430f, 528.63f, 421.32f)
                quadTo(520f, 412.65f, 520f, 399.82f)
                quadTo(520f, 387f, 528.63f, 378.5f)
                quadTo(537.25f, 370f, 550f, 370f)
                lineTo(700f, 370f)
                lineTo(700f, 270f)
                lineTo(510f, 270f)
                quadTo(497.25f, 270f, 488.63f, 261.32f)
                quadTo(480f, 252.65f, 480f, 239.82f)
                quadTo(480f, 227f, 488.63f, 218.5f)
                quadTo(497.25f, 210f, 510f, 210f)
                lineTo(700f, 210f)
                lineTo(700f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 450f)
                lineTo(370f, 450f)
                quadTo(402f, 450f, 429.5f, 460f)
                quadTo(457f, 470f, 477f, 489f)
                quadTo(499f, 510f, 519.5f, 520f)
                quadTo(540f, 530f, 560f, 530f)
                close()
                moveTo(480f, 700f)
                quadTo(541f, 700f, 591.5f, 670f)
                quadTo(642f, 640f, 671f, 590f)
                lineTo(560f, 590f)
                quadTo(531f, 590f, 504f, 580f)
                quadTo(477f, 570f, 456f, 551f)
                quadTo(433f, 530f, 411.5f, 520f)
                quadTo(390f, 510f, 370f, 510f)
                lineTo(262f, 510f)
                quadTo(273f, 591f, 334.5f, 645.5f)
                quadTo(396f, 700f, 480f, 700f)
                close()
                moveTo(456f, 510f)
                close()
            }
        }.build()
        return _Fluid!!
    }

@Suppress("ObjectPropertyName")
private var _Fluid: ImageVector? = null

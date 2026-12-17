package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Blind: ImageVector
    get() {
        if (_Blind != null) {
            return _Blind!!
        }
        _Blind = ImageVector.Builder(
            name = "Blind",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 900f)
                lineTo(192f, 864f)
                lineTo(296f, 725f)
                lineTo(288f, 534f)
                quadTo(286f, 483f, 293.5f, 425f)
                quadTo(301f, 367f, 317f, 323f)
                lineTo(220f, 379f)
                lineTo(220f, 490f)
                lineTo(160f, 490f)
                lineTo(160f, 344f)
                lineTo(327f, 248f)
                quadTo(344f, 238f, 360f, 233f)
                quadTo(376f, 228f, 391f, 228f)
                quadTo(415f, 228f, 433.5f, 239.5f)
                quadTo(452f, 251f, 461f, 273f)
                lineTo(487f, 332f)
                quadTo(506f, 375f, 560f, 402.5f)
                quadTo(614f, 430f, 680f, 430f)
                lineTo(680f, 490f)
                lineTo(634f, 490f)
                lineTo(863f, 885f)
                lineTo(837f, 900f)
                lineTo(595f, 482f)
                quadTo(553f, 472f, 508.5f, 441.5f)
                quadTo(464f, 411f, 441f, 375f)
                quadTo(429f, 409f, 422.5f, 448.5f)
                quadTo(416f, 488f, 418f, 520f)
                lineTo(515f, 657f)
                lineTo(515f, 900f)
                lineTo(455f, 900f)
                lineTo(455f, 681f)
                lineTo(370f, 586f)
                lineTo(360f, 740f)
                lineTo(240f, 900f)
                close()
                moveTo(406.5f, 164.5f)
                quadTo(385f, 143f, 385f, 113f)
                quadTo(385f, 83f, 406.5f, 61.5f)
                quadTo(428f, 40f, 458f, 40f)
                quadTo(488f, 40f, 509.5f, 61.5f)
                quadTo(531f, 83f, 531f, 113f)
                quadTo(531f, 143f, 509.5f, 164.5f)
                quadTo(488f, 186f, 458f, 186f)
                quadTo(428f, 186f, 406.5f, 164.5f)
                close()
            }
        }.build()
        return _Blind!!
    }

@Suppress("ObjectPropertyName")
private var _Blind: ImageVector? = null

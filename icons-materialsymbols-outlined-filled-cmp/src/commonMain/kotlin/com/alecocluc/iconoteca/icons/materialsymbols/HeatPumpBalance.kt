package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HeatPumpBalance: ImageVector
    get() {
        if (_HeatPumpBalance != null) {
            return _HeatPumpBalance!!
        }
        _HeatPumpBalance = ImageVector.Builder(
            name = "HeatPumpBalance",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(352.5f, 701f)
                quadTo(385f, 668f, 385f, 621f)
                lineTo(385f, 377f)
                quadTo(385f, 355f, 400.5f, 339.5f)
                quadTo(416f, 324f, 438f, 324f)
                quadTo(460f, 324f, 475f, 339.5f)
                quadTo(490f, 355f, 490f, 377f)
                lineTo(490f, 621f)
                quadTo(490f, 668f, 523f, 701f)
                quadTo(556f, 734f, 603f, 734f)
                quadTo(650f, 734f, 682.5f, 701f)
                quadTo(715f, 668f, 715f, 621f)
                lineTo(715f, 334f)
                quadTo(715f, 313f, 729.5f, 298.5f)
                quadTo(744f, 284f, 765f, 284f)
                lineTo(846f, 284f)
                lineTo(788f, 340f)
                lineTo(830f, 383f)
                lineTo(960f, 254f)
                lineTo(830f, 124f)
                lineTo(788f, 167f)
                lineTo(845f, 224f)
                lineTo(765f, 224f)
                quadTo(719f, 224f, 687f, 256f)
                quadTo(655f, 288f, 655f, 334f)
                lineTo(655f, 621f)
                quadTo(655f, 643f, 640f, 658.5f)
                quadTo(625f, 674f, 603f, 674f)
                quadTo(581f, 674f, 565.5f, 658.5f)
                quadTo(550f, 643f, 550f, 621f)
                lineTo(550f, 377f)
                quadTo(550f, 330f, 517.5f, 297f)
                quadTo(485f, 264f, 438f, 264f)
                quadTo(391f, 264f, 358f, 297f)
                quadTo(325f, 330f, 325f, 377f)
                lineTo(325f, 621f)
                quadTo(325f, 643f, 310f, 658.5f)
                quadTo(295f, 674f, 273f, 674f)
                quadTo(251f, 674f, 235.5f, 658.5f)
                quadTo(220f, 643f, 220f, 621f)
                lineTo(220f, 264f)
                lineTo(160f, 264f)
                lineTo(160f, 621f)
                quadTo(160f, 668f, 193f, 701f)
                quadTo(226f, 734f, 273f, 734f)
                quadTo(320f, 734f, 352.5f, 701f)
                close()
                moveTo(100f, 864f)
                quadTo(75f, 864f, 57.5f, 846.5f)
                quadTo(40f, 829f, 40f, 804f)
                lineTo(40f, 469f)
                lineTo(920f, 469f)
                lineTo(920f, 804f)
                quadTo(920f, 829f, 902.5f, 846.5f)
                quadTo(885f, 864f, 860f, 864f)
                lineTo(100f, 864f)
                close()
            }
        }.build()
        return _HeatPumpBalance!!
    }

@Suppress("ObjectPropertyName")
private var _HeatPumpBalance: ImageVector? = null

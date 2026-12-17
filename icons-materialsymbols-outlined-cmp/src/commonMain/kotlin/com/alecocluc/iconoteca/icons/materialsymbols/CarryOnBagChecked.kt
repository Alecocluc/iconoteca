package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.CarryOnBagChecked: ImageVector
    get() {
        if (_CarryOnBagChecked != null) {
            return _CarryOnBagChecked!!
        }
        _CarryOnBagChecked = ImageVector.Builder(
            name = "CarryOnBagChecked",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(698f, 810f)
                lineTo(839f, 668f)
                lineTo(811f, 640f)
                lineTo(698f, 754f)
                lineTo(639f, 694f)
                lineTo(611f, 723f)
                lineTo(698f, 810f)
                close()
                moveTo(358f, 765f)
                lineTo(358f, 356f)
                lineTo(292f, 356f)
                lineTo(292f, 765f)
                lineTo(358f, 765f)
                close()
                moveTo(488f, 825f)
                lineTo(292f, 825f)
                quadTo(268f, 825f, 250f, 807f)
                quadTo(232f, 789f, 232f, 765f)
                lineTo(232f, 356f)
                quadTo(232f, 332f, 250f, 314f)
                quadTo(268f, 296f, 292f, 296f)
                lineTo(573f, 296f)
                lineTo(573f, 140f)
                lineTo(549f, 140f)
                quadTo(525f, 140f, 507f, 122f)
                quadTo(489f, 104f, 489f, 80f)
                lineTo(633f, 80f)
                lineTo(633f, 483f)
                quadTo(619f, 488f, 602.5f, 497f)
                quadTo(586f, 506f, 573f, 517f)
                lineTo(573f, 356f)
                lineTo(418f, 356f)
                lineTo(418f, 765f)
                lineTo(472f, 765f)
                quadTo(473f, 780f, 477f, 795.5f)
                quadTo(481f, 811f, 488f, 825f)
                close()
                moveTo(862.5f, 587.5f)
                quadTo(919f, 644f, 919f, 725f)
                quadTo(919f, 806f, 862.5f, 862.5f)
                quadTo(806f, 919f, 725f, 919f)
                quadTo(644f, 919f, 587.5f, 862.5f)
                quadTo(531f, 806f, 531f, 725f)
                quadTo(531f, 644f, 587.5f, 587.5f)
                quadTo(644f, 531f, 725f, 531f)
                quadTo(806f, 531f, 862.5f, 587.5f)
                close()
                moveTo(388f, 560f)
                close()
                moveTo(358f, 765f)
                lineTo(358f, 356f)
                lineTo(358f, 765f)
                close()
                moveTo(418f, 765f)
                lineTo(418f, 356f)
                lineTo(418f, 765f)
                close()
            }
        }.build()
        return _CarryOnBagChecked!!
    }

@Suppress("ObjectPropertyName")
private var _CarryOnBagChecked: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CarryOnBagChecked: ImageVector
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
                moveTo(587.5f, 862.5f)
                quadTo(531f, 806f, 531f, 725f)
                quadTo(531f, 644f, 587.5f, 587.5f)
                quadTo(644f, 531f, 725f, 531f)
                quadTo(806f, 531f, 862.5f, 587.5f)
                quadTo(919f, 644f, 919f, 725f)
                quadTo(919f, 806f, 862.5f, 862.5f)
                quadTo(806f, 919f, 725f, 919f)
                quadTo(644f, 919f, 587.5f, 862.5f)
                close()
                moveTo(368f, 825f)
                lineTo(368f, 296f)
                lineTo(573f, 296f)
                lineTo(573f, 140f)
                lineTo(550f, 140f)
                quadTo(524f, 140f, 506.5f, 122.5f)
                quadTo(489f, 105f, 489f, 80f)
                lineTo(633f, 80f)
                lineTo(633f, 484f)
                quadTo(559f, 515f, 515f, 580f)
                quadTo(471f, 645f, 471f, 725f)
                quadTo(471f, 751f, 475f, 776f)
                quadTo(479f, 801f, 488f, 825f)
                lineTo(368f, 825f)
                close()
                moveTo(292f, 825f)
                quadTo(267f, 825f, 249.5f, 807.5f)
                quadTo(232f, 790f, 232f, 765f)
                lineTo(232f, 356f)
                quadTo(232f, 331f, 249.5f, 313.5f)
                quadTo(267f, 296f, 292f, 296f)
                lineTo(338f, 296f)
                lineTo(338f, 825f)
                lineTo(292f, 825f)
                close()
            }
        }.build()
        return _CarryOnBagChecked!!
    }

@Suppress("ObjectPropertyName")
private var _CarryOnBagChecked: ImageVector? = null

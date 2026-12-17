package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FormatColorText: ImageVector
    get() {
        if (_FormatColorText != null) {
            return _FormatColorText!!
        }
        _FormatColorText = ImageVector.Builder(
            name = "FormatColorText",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 960f)
                lineTo(80f, 800f)
                lineTo(880f, 800f)
                lineTo(880f, 960f)
                lineTo(80f, 960f)
                close()
                moveTo(220f, 680f)
                lineTo(440f, 120f)
                lineTo(520f, 120f)
                lineTo(740f, 680f)
                lineTo(665f, 680f)
                lineTo(608f, 530f)
                lineTo(352f, 530f)
                lineTo(295f, 680f)
                lineTo(220f, 680f)
                close()
                moveTo(376f, 466f)
                lineTo(584f, 466f)
                lineTo(482f, 195f)
                lineTo(478f, 195f)
                lineTo(376f, 466f)
                close()
            }
        }.build()
        return _FormatColorText!!
    }

@Suppress("ObjectPropertyName")
private var _FormatColorText: ImageVector? = null

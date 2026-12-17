package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Shift: ImageVector
    get() {
        if (_Shift != null) {
            return _Shift!!
        }
        _Shift = ImageVector.Builder(
            name = "Shift",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 840f)
                lineTo(320f, 530f)
                lineTo(120f, 530f)
                lineTo(480f, 80f)
                lineTo(840f, 530f)
                lineTo(640f, 530f)
                lineTo(640f, 840f)
                lineTo(320f, 840f)
                close()
            }
        }.build()
        return _Shift!!
    }

@Suppress("ObjectPropertyName")
private var _Shift: ImageVector? = null

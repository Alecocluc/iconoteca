package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AlignJustifyFlexStart: ImageVector
    get() {
        if (_AlignJustifyFlexStart != null) {
            return _AlignJustifyFlexStart!!
        }
        _AlignJustifyFlexStart = ImageVector.Builder(
            name = "AlignJustifyFlexStart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 80f)
                lineTo(140f, 80f)
                lineTo(140f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(530f, 670f)
                lineTo(530f, 290f)
                lineTo(630f, 290f)
                lineTo(630f, 670f)
                lineTo(530f, 670f)
                close()
                moveTo(290f, 670f)
                lineTo(290f, 290f)
                lineTo(390f, 290f)
                lineTo(390f, 670f)
                lineTo(290f, 670f)
                close()
            }
        }.build()
        return _AlignJustifyFlexStart!!
    }

@Suppress("ObjectPropertyName")
private var _AlignJustifyFlexStart: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AlignStart: ImageVector
    get() {
        if (_AlignStart != null) {
            return _AlignStart!!
        }
        _AlignStart = ImageVector.Builder(
            name = "AlignStart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 140f)
                lineTo(80f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 140f)
                lineTo(80f, 140f)
                close()
                moveTo(290f, 390f)
                lineTo(290f, 290f)
                lineTo(670f, 290f)
                lineTo(670f, 390f)
                lineTo(290f, 390f)
                close()
                moveTo(290f, 630f)
                lineTo(290f, 530f)
                lineTo(670f, 530f)
                lineTo(670f, 630f)
                lineTo(290f, 630f)
                close()
            }
        }.build()
        return _AlignStart!!
    }

@Suppress("ObjectPropertyName")
private var _AlignStart: ImageVector? = null

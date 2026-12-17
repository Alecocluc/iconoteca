package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AlignHorizontalLeft: ImageVector
    get() {
        if (_AlignHorizontalLeft != null) {
            return _AlignHorizontalLeft!!
        }
        _AlignHorizontalLeft = ImageVector.Builder(
            name = "AlignHorizontalLeft",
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
                moveTo(240f, 670f)
                lineTo(240f, 570f)
                lineTo(640f, 570f)
                lineTo(640f, 670f)
                lineTo(240f, 670f)
                close()
                moveTo(240f, 390f)
                lineTo(240f, 290f)
                lineTo(880f, 290f)
                lineTo(880f, 390f)
                lineTo(240f, 390f)
                close()
            }
        }.build()
        return _AlignHorizontalLeft!!
    }

@Suppress("ObjectPropertyName")
private var _AlignHorizontalLeft: ImageVector? = null

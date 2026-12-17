package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LteMobiledata: ImageVector
    get() {
        if (_LteMobiledata != null) {
            return _LteMobiledata!!
        }
        _LteMobiledata = ImageVector.Builder(
            name = "LteMobiledata",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 640f)
                lineTo(160f, 320f)
                lineTo(220f, 320f)
                lineTo(220f, 580f)
                lineTo(343f, 580f)
                lineTo(343f, 640f)
                lineTo(160f, 640f)
                close()
                moveTo(448f, 640f)
                lineTo(448f, 380f)
                lineTo(363f, 380f)
                lineTo(363f, 320f)
                lineTo(593f, 320f)
                lineTo(593f, 380f)
                lineTo(508f, 380f)
                lineTo(508f, 640f)
                lineTo(448f, 640f)
                close()
                moveTo(657f, 640f)
                lineTo(657f, 320f)
                lineTo(840f, 320f)
                lineTo(840f, 380f)
                lineTo(717f, 380f)
                lineTo(717f, 450f)
                lineTo(840f, 450f)
                lineTo(840f, 510f)
                lineTo(717f, 510f)
                lineTo(717f, 580f)
                lineTo(840f, 580f)
                lineTo(840f, 640f)
                lineTo(657f, 640f)
                close()
            }
        }.build()
        return _LteMobiledata!!
    }

@Suppress("ObjectPropertyName")
private var _LteMobiledata: ImageVector? = null

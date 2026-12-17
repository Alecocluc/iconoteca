package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.EMobiledata: ImageVector
    get() {
        if (_EMobiledata != null) {
            return _EMobiledata!!
        }
        _EMobiledata = ImageVector.Builder(
            name = "EMobiledata",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 680f)
                lineTo(320f, 280f)
                lineTo(640f, 280f)
                lineTo(640f, 340f)
                lineTo(380f, 340f)
                lineTo(380f, 450f)
                lineTo(640f, 450f)
                lineTo(640f, 510f)
                lineTo(380f, 510f)
                lineTo(380f, 620f)
                lineTo(640f, 620f)
                lineTo(640f, 680f)
                lineTo(320f, 680f)
                close()
            }
        }.build()
        return _EMobiledata!!
    }

@Suppress("ObjectPropertyName")
private var _EMobiledata: ImageVector? = null

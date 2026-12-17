package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ExpandAll: ImageVector
    get() {
        if (_ExpandAll != null) {
            return _ExpandAll!!
        }
        _ExpandAll = ImageVector.Builder(
            name = "ExpandAll",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                lineTo(240f, 640f)
                lineTo(284f, 596f)
                lineTo(480f, 792f)
                lineTo(676f, 596f)
                lineTo(720f, 640f)
                lineTo(480f, 880f)
                close()
                moveTo(284f, 364f)
                lineTo(240f, 320f)
                lineTo(480f, 80f)
                lineTo(720f, 320f)
                lineTo(676f, 364f)
                lineTo(480f, 168f)
                lineTo(284f, 364f)
                close()
            }
        }.build()
        return _ExpandAll!!
    }

@Suppress("ObjectPropertyName")
private var _ExpandAll: ImageVector? = null

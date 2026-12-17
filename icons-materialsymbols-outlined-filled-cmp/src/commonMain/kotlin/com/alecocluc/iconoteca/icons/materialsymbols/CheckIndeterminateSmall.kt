package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CheckIndeterminateSmall: ImageVector
    get() {
        if (_CheckIndeterminateSmall != null) {
            return _CheckIndeterminateSmall!!
        }
        _CheckIndeterminateSmall = ImageVector.Builder(
            name = "CheckIndeterminateSmall",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 510f)
                lineTo(240f, 450f)
                lineTo(720f, 450f)
                lineTo(720f, 510f)
                lineTo(240f, 510f)
                close()
            }
        }.build()
        return _CheckIndeterminateSmall!!
    }

@Suppress("ObjectPropertyName")
private var _CheckIndeterminateSmall: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.AutoReadPlay: ImageVector
    get() {
        if (_AutoReadPlay != null) {
            return _AutoReadPlay!!
        }
        _AutoReadPlay = ImageVector.Builder(
            name = "AutoReadPlay",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(407f, 549f)
                lineTo(628f, 400f)
                lineTo(407f, 252f)
                lineTo(407f, 549f)
                close()
                moveTo(80f, 880f)
                lineTo(80f, 80f)
                lineTo(880f, 80f)
                lineTo(880f, 720f)
                lineTo(240f, 720f)
                lineTo(80f, 880f)
                close()
            }
        }.build()
        return _AutoReadPlay!!
    }

@Suppress("ObjectPropertyName")
private var _AutoReadPlay: ImageVector? = null

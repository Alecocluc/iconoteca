package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Hov: ImageVector
    get() {
        if (_Hov != null) {
            return _Hov!!
        }
        _Hov = ImageVector.Builder(
            name = "Hov",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                lineTo(240f, 480f)
                lineTo(480f, 80f)
                lineTo(720f, 480f)
                lineTo(480f, 880f)
                close()
                moveTo(480f, 763f)
                lineTo(650f, 480f)
                lineTo(480f, 197f)
                lineTo(310f, 480f)
                lineTo(480f, 763f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Hov!!
    }

@Suppress("ObjectPropertyName")
private var _Hov: ImageVector? = null

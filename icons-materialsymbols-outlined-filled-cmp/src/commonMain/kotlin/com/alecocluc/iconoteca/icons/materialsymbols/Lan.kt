package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Lan: ImageVector
    get() {
        if (_Lan != null) {
            return _Lan!!
        }
        _Lan = ImageVector.Builder(
            name = "Lan",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 880f)
                lineTo(120f, 610f)
                lineTo(240f, 610f)
                lineTo(240f, 450f)
                lineTo(450f, 450f)
                lineTo(450f, 350f)
                lineTo(330f, 350f)
                lineTo(330f, 80f)
                lineTo(630f, 80f)
                lineTo(630f, 350f)
                lineTo(510f, 350f)
                lineTo(510f, 450f)
                lineTo(720f, 450f)
                lineTo(720f, 610f)
                lineTo(840f, 610f)
                lineTo(840f, 880f)
                lineTo(540f, 880f)
                lineTo(540f, 610f)
                lineTo(660f, 610f)
                lineTo(660f, 510f)
                lineTo(300f, 510f)
                lineTo(300f, 610f)
                lineTo(420f, 610f)
                lineTo(420f, 880f)
                lineTo(120f, 880f)
                close()
            }
        }.build()
        return _Lan!!
    }

@Suppress("ObjectPropertyName")
private var _Lan: ImageVector? = null

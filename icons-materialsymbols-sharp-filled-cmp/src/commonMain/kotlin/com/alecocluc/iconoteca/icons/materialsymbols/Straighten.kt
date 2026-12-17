package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Straighten: ImageVector
    get() {
        if (_Straighten != null) {
            return _Straighten!!
        }
        _Straighten = ImageVector.Builder(
            name = "Straighten",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 720f)
                lineTo(80f, 240f)
                lineTo(270f, 240f)
                lineTo(270f, 480f)
                lineTo(330f, 480f)
                lineTo(330f, 240f)
                lineTo(450f, 240f)
                lineTo(450f, 480f)
                lineTo(510f, 480f)
                lineTo(510f, 240f)
                lineTo(630f, 240f)
                lineTo(630f, 480f)
                lineTo(690f, 480f)
                lineTo(690f, 240f)
                lineTo(880f, 240f)
                lineTo(880f, 720f)
                lineTo(80f, 720f)
                close()
            }
        }.build()
        return _Straighten!!
    }

@Suppress("ObjectPropertyName")
private var _Straighten: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Straighten: ImageVector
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
                lineTo(880f, 240f)
                lineTo(880f, 720f)
                lineTo(80f, 720f)
                close()
                moveTo(140f, 660f)
                lineTo(820f, 660f)
                lineTo(820f, 300f)
                lineTo(690f, 300f)
                lineTo(690f, 480f)
                lineTo(630f, 480f)
                lineTo(630f, 300f)
                lineTo(510f, 300f)
                lineTo(510f, 480f)
                lineTo(450f, 480f)
                lineTo(450f, 300f)
                lineTo(330f, 300f)
                lineTo(330f, 480f)
                lineTo(270f, 480f)
                lineTo(270f, 300f)
                lineTo(140f, 300f)
                lineTo(140f, 660f)
                close()
                moveTo(270f, 480f)
                lineTo(330f, 480f)
                lineTo(270f, 480f)
                close()
                moveTo(450f, 480f)
                lineTo(510f, 480f)
                lineTo(450f, 480f)
                close()
                moveTo(630f, 480f)
                lineTo(690f, 480f)
                lineTo(630f, 480f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Straighten!!
    }

@Suppress("ObjectPropertyName")
private var _Straighten: ImageVector? = null

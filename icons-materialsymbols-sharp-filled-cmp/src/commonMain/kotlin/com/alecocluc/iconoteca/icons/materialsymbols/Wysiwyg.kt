package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Wysiwyg: ImageVector
    get() {
        if (_Wysiwyg != null) {
            return _Wysiwyg!!
        }
        _Wysiwyg = ImageVector.Builder(
            name = "Wysiwyg",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 260f)
                lineTo(180f, 260f)
                lineTo(180f, 780f)
                close()
                moveTo(280f, 470f)
                lineTo(280f, 410f)
                lineTo(670f, 410f)
                lineTo(670f, 470f)
                lineTo(280f, 470f)
                close()
                moveTo(280f, 630f)
                lineTo(280f, 570f)
                lineTo(510f, 570f)
                lineTo(510f, 630f)
                lineTo(280f, 630f)
                close()
            }
        }.build()
        return _Wysiwyg!!
    }

@Suppress("ObjectPropertyName")
private var _Wysiwyg: ImageVector? = null

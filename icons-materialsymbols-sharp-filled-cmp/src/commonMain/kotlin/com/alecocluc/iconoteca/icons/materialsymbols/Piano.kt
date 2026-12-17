package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Piano: ImageVector
    get() {
        if (_Piano != null) {
            return _Piano!!
        }
        _Piano = ImageVector.Builder(
            name = "Piano",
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
                lineTo(337f, 780f)
                lineTo(337f, 570f)
                lineTo(287f, 570f)
                lineTo(287f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(623f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(673f, 180f)
                lineTo(673f, 570f)
                lineTo(623f, 570f)
                lineTo(623f, 780f)
                close()
                moveTo(377f, 780f)
                lineTo(583f, 780f)
                lineTo(583f, 570f)
                lineTo(533f, 570f)
                lineTo(533f, 180f)
                lineTo(427f, 180f)
                lineTo(427f, 570f)
                lineTo(377f, 570f)
                lineTo(377f, 780f)
                close()
            }
        }.build()
        return _Piano!!
    }

@Suppress("ObjectPropertyName")
private var _Piano: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Analytics: ImageVector
    get() {
        if (_Analytics != null) {
            return _Analytics!!
        }
        _Analytics = ImageVector.Builder(
            name = "Analytics",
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
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(284f, 683f)
                lineTo(344f, 683f)
                lineTo(344f, 478f)
                lineTo(284f, 478f)
                lineTo(284f, 683f)
                close()
                moveTo(616f, 683f)
                lineTo(676f, 683f)
                lineTo(676f, 263f)
                lineTo(616f, 263f)
                lineTo(616f, 683f)
                close()
                moveTo(450f, 683f)
                lineTo(510f, 683f)
                lineTo(510f, 565f)
                lineTo(450f, 565f)
                lineTo(450f, 683f)
                close()
                moveTo(450f, 478f)
                lineTo(510f, 478f)
                lineTo(510f, 418f)
                lineTo(450f, 418f)
                lineTo(450f, 478f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _Analytics!!
    }

@Suppress("ObjectPropertyName")
private var _Analytics: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.DeveloperGuide: ImageVector
    get() {
        if (_DeveloperGuide != null) {
            return _DeveloperGuide!!
        }
        _DeveloperGuide = ImageVector.Builder(
            name = "DeveloperGuide",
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
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(676f, 180f)
                lineTo(676f, 459f)
                lineTo(578f, 400f)
                lineTo(480f, 459f)
                lineTo(480f, 180f)
                lineTo(180f, 180f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _DeveloperGuide!!
    }

@Suppress("ObjectPropertyName")
private var _DeveloperGuide: ImageVector? = null

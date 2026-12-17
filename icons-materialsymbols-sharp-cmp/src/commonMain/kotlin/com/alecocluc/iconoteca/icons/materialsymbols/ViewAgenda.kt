package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ViewAgenda: ImageVector
    get() {
        if (_ViewAgenda != null) {
            return _ViewAgenda!!
        }
        _ViewAgenda = ImageVector.Builder(
            name = "ViewAgenda",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 510f)
                lineTo(840f, 510f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 570f)
                lineTo(180f, 570f)
                lineTo(180f, 780f)
                close()
                moveTo(120f, 450f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 450f)
                lineTo(120f, 450f)
                close()
                moveTo(180f, 390f)
                lineTo(780f, 390f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 390f)
                close()
                moveTo(180f, 570f)
                lineTo(180f, 780f)
                lineTo(180f, 570f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 390f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _ViewAgenda!!
    }

@Suppress("ObjectPropertyName")
private var _ViewAgenda: ImageVector? = null

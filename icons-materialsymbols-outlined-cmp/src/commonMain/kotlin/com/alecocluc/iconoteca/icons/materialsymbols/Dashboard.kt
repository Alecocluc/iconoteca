package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Dashboard: ImageVector
    get() {
        if (_Dashboard != null) {
            return _Dashboard!!
        }
        _Dashboard = ImageVector.Builder(
            name = "Dashboard",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(510f, 390f)
                lineTo(510f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 390f)
                lineTo(510f, 390f)
                close()
                moveTo(120f, 510f)
                lineTo(120f, 120f)
                lineTo(450f, 120f)
                lineTo(450f, 510f)
                lineTo(120f, 510f)
                close()
                moveTo(510f, 840f)
                lineTo(510f, 450f)
                lineTo(840f, 450f)
                lineTo(840f, 840f)
                lineTo(510f, 840f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 570f)
                lineTo(450f, 570f)
                lineTo(450f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 450f)
                lineTo(390f, 450f)
                lineTo(390f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 450f)
                close()
                moveTo(570f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 510f)
                lineTo(570f, 510f)
                lineTo(570f, 780f)
                close()
                moveTo(570f, 330f)
                lineTo(780f, 330f)
                lineTo(780f, 180f)
                lineTo(570f, 180f)
                lineTo(570f, 330f)
                close()
                moveTo(180f, 780f)
                lineTo(390f, 780f)
                lineTo(390f, 630f)
                lineTo(180f, 630f)
                lineTo(180f, 780f)
                close()
                moveTo(390f, 450f)
                close()
                moveTo(570f, 330f)
                close()
                moveTo(570f, 510f)
                close()
                moveTo(390f, 630f)
                close()
            }
        }.build()
        return _Dashboard!!
    }

@Suppress("ObjectPropertyName")
private var _Dashboard: ImageVector? = null

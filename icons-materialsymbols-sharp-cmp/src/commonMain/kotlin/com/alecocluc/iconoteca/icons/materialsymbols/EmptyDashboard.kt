package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.EmptyDashboard: ImageVector
    get() {
        if (_EmptyDashboard != null) {
            return _EmptyDashboard!!
        }
        _EmptyDashboard = ImageVector.Builder(
            name = "EmptyDashboard",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 740f)
                lineTo(460f, 740f)
                lineTo(460f, 560f)
                lineTo(220f, 560f)
                lineTo(220f, 740f)
                close()
                moveTo(220f, 520f)
                lineTo(460f, 520f)
                lineTo(460f, 220f)
                lineTo(220f, 220f)
                lineTo(220f, 520f)
                close()
                moveTo(500f, 740f)
                lineTo(740f, 740f)
                lineTo(740f, 440f)
                lineTo(500f, 440f)
                lineTo(500f, 740f)
                close()
                moveTo(500f, 400f)
                lineTo(740f, 400f)
                lineTo(740f, 220f)
                lineTo(500f, 220f)
                lineTo(500f, 400f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 240f)
                lineTo(900f, 240f)
                lineTo(900f, 300f)
                lineTo(840f, 300f)
                lineTo(840f, 450f)
                lineTo(900f, 450f)
                lineTo(900f, 510f)
                lineTo(840f, 510f)
                lineTo(840f, 660f)
                lineTo(900f, 660f)
                lineTo(900f, 720f)
                lineTo(840f, 720f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _EmptyDashboard!!
    }

@Suppress("ObjectPropertyName")
private var _EmptyDashboard: ImageVector? = null

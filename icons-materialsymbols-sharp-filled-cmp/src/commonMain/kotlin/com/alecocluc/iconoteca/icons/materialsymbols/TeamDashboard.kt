package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.TeamDashboard: ImageVector
    get() {
        if (_TeamDashboard != null) {
            return _TeamDashboard!!
        }
        _TeamDashboard = ImageVector.Builder(
            name = "TeamDashboard",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(410f, 840f)
                lineTo(410f, 500f)
                lineTo(120f, 500f)
                lineTo(120f, 840f)
                lineTo(410f, 840f)
                close()
                moveTo(470f, 840f)
                lineTo(840f, 840f)
                lineTo(840f, 500f)
                lineTo(470f, 500f)
                lineTo(470f, 840f)
                close()
                moveTo(120f, 440f)
                lineTo(840f, 440f)
                lineTo(840f, 120f)
                lineTo(120f, 120f)
                lineTo(120f, 440f)
                close()
            }
        }.build()
        return _TeamDashboard!!
    }

@Suppress("ObjectPropertyName")
private var _TeamDashboard: ImageVector? = null

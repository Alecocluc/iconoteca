package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.SpaceDashboard: ImageVector
    get() {
        if (_SpaceDashboard != null) {
            return _SpaceDashboard!!
        }
        _SpaceDashboard = ImageVector.Builder(
            name = "SpaceDashboard",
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
                lineTo(450f, 120f)
                lineTo(450f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(510f, 419f)
                lineTo(510f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 419f)
                lineTo(510f, 419f)
                close()
                moveTo(840f, 840f)
                lineTo(510f, 840f)
                lineTo(510f, 479f)
                lineTo(840f, 479f)
                lineTo(840f, 840f)
                close()
            }
        }.build()
        return _SpaceDashboard!!
    }

@Suppress("ObjectPropertyName")
private var _SpaceDashboard: ImageVector? = null

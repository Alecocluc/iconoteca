package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.SideNavigation: ImageVector
    get() {
        if (_SideNavigation != null) {
            return _SideNavigation!!
        }
        _SideNavigation = ImageVector.Builder(
            name = "SideNavigation",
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
                moveTo(480f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(480f, 180f)
                lineTo(480f, 780f)
                close()
            }
        }.build()
        return _SideNavigation!!
    }

@Suppress("ObjectPropertyName")
private var _SideNavigation: ImageVector? = null

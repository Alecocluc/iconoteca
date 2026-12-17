package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.DashboardCustomize: ImageVector
    get() {
        if (_DashboardCustomize != null) {
            return _DashboardCustomize!!
        }
        _DashboardCustomize = ImageVector.Builder(
            name = "DashboardCustomize",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 120f)
                lineTo(450f, 120f)
                lineTo(450f, 450f)
                lineTo(120f, 450f)
                lineTo(120f, 120f)
                close()
                moveTo(180f, 179f)
                lineTo(180f, 367f)
                lineTo(180f, 179f)
                close()
                moveTo(510f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 450f)
                lineTo(510f, 450f)
                lineTo(510f, 120f)
                close()
                moveTo(593f, 179f)
                lineTo(593f, 367f)
                lineTo(593f, 179f)
                close()
                moveTo(120f, 510f)
                lineTo(450f, 510f)
                lineTo(450f, 840f)
                lineTo(120f, 840f)
                lineTo(120f, 510f)
                close()
                moveTo(180f, 591f)
                lineTo(180f, 780f)
                lineTo(180f, 591f)
                close()
                moveTo(645f, 510f)
                lineTo(705f, 510f)
                lineTo(705f, 645f)
                lineTo(840f, 645f)
                lineTo(840f, 705f)
                lineTo(705f, 705f)
                lineTo(705f, 840f)
                lineTo(645f, 840f)
                lineTo(645f, 705f)
                lineTo(510f, 705f)
                lineTo(510f, 645f)
                lineTo(645f, 645f)
                lineTo(645f, 510f)
                close()
                moveTo(570f, 180f)
                lineTo(570f, 390f)
                lineTo(780f, 390f)
                lineTo(780f, 180f)
                lineTo(570f, 180f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 390f)
                lineTo(390f, 390f)
                lineTo(390f, 180f)
                lineTo(180f, 180f)
                close()
                moveTo(180f, 570f)
                lineTo(180f, 780f)
                lineTo(390f, 780f)
                lineTo(390f, 570f)
                lineTo(180f, 570f)
                close()
            }
        }.build()
        return _DashboardCustomize!!
    }

@Suppress("ObjectPropertyName")
private var _DashboardCustomize: ImageVector? = null

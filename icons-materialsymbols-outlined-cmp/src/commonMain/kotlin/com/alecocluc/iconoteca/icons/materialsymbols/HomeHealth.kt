package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.HomeHealth: ImageVector
    get() {
        if (_HomeHealth != null) {
            return _HomeHealth!!
        }
        _HomeHealth = ImageVector.Builder(
            name = "HomeHealth",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(430f, 670f)
                lineTo(530f, 670f)
                lineTo(530f, 570f)
                lineTo(630f, 570f)
                lineTo(630f, 470f)
                lineTo(530f, 470f)
                lineTo(530f, 370f)
                lineTo(430f, 370f)
                lineTo(430f, 470f)
                lineTo(330f, 470f)
                lineTo(330f, 570f)
                lineTo(430f, 570f)
                lineTo(430f, 670f)
                close()
                moveTo(160f, 840f)
                lineTo(160f, 360f)
                lineTo(480f, 120f)
                lineTo(800f, 360f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(220f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 386f)
                lineTo(480f, 197f)
                lineTo(220f, 386f)
                lineTo(220f, 780f)
                close()
                moveTo(480f, 488f)
                close()
            }
        }.build()
        return _HomeHealth!!
    }

@Suppress("ObjectPropertyName")
private var _HomeHealth: ImageVector? = null

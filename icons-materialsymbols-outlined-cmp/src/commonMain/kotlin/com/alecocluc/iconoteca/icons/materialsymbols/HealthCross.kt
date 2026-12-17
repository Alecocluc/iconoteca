package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.HealthCross: ImageVector
    get() {
        if (_HealthCross != null) {
            return _HealthCross!!
        }
        _HealthCross = ImageVector.Builder(
            name = "HealthCross",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(327f, 840f)
                lineTo(327f, 633f)
                lineTo(120f, 633f)
                lineTo(120f, 326f)
                lineTo(327f, 326f)
                lineTo(327f, 120f)
                lineTo(634f, 120f)
                lineTo(634f, 326f)
                lineTo(840f, 326f)
                lineTo(840f, 633f)
                lineTo(634f, 633f)
                lineTo(634f, 840f)
                lineTo(327f, 840f)
                close()
                moveTo(387f, 780f)
                lineTo(574f, 780f)
                lineTo(574f, 573f)
                lineTo(780f, 573f)
                lineTo(780f, 386f)
                lineTo(574f, 386f)
                lineTo(574f, 180f)
                lineTo(387f, 180f)
                lineTo(387f, 386f)
                lineTo(180f, 386f)
                lineTo(180f, 573f)
                lineTo(387f, 573f)
                lineTo(387f, 780f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _HealthCross!!
    }

@Suppress("ObjectPropertyName")
private var _HealthCross: ImageVector? = null

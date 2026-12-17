package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.HealthCross: ImageVector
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
                moveTo(357f, 840f)
                quadTo(344.25f, 840f, 335.63f, 831.37f)
                quadTo(327f, 822.75f, 327f, 810f)
                lineTo(327f, 633f)
                lineTo(150f, 633f)
                quadTo(137.25f, 633f, 128.63f, 624.37f)
                quadTo(120f, 615.75f, 120f, 603f)
                lineTo(120f, 356f)
                quadTo(120f, 343.25f, 128.63f, 334.62f)
                quadTo(137.25f, 326f, 150f, 326f)
                lineTo(327f, 326f)
                lineTo(327f, 150f)
                quadTo(327f, 137.25f, 335.63f, 128.62f)
                quadTo(344.25f, 120f, 357f, 120f)
                lineTo(604f, 120f)
                quadTo(616.75f, 120f, 625.38f, 128.62f)
                quadTo(634f, 137.25f, 634f, 150f)
                lineTo(634f, 326f)
                lineTo(810f, 326f)
                quadTo(822.75f, 326f, 831.38f, 334.62f)
                quadTo(840f, 343.25f, 840f, 356f)
                lineTo(840f, 603f)
                quadTo(840f, 615.75f, 831.38f, 624.37f)
                quadTo(822.75f, 633f, 810f, 633f)
                lineTo(634f, 633f)
                lineTo(634f, 810f)
                quadTo(634f, 822.75f, 625.38f, 831.37f)
                quadTo(616.75f, 840f, 604f, 840f)
                lineTo(357f, 840f)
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

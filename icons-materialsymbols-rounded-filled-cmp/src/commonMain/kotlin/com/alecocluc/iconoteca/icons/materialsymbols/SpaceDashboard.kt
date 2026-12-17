package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SpaceDashboard: ImageVector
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
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 155.25f, 137.63f, 137.62f)
                quadTo(155.25f, 120f, 180f, 120f)
                lineTo(390f, 120f)
                quadTo(414.75f, 120f, 432.38f, 137.62f)
                quadTo(450f, 155.25f, 450f, 180f)
                lineTo(450f, 780f)
                quadTo(450f, 804.75f, 432.38f, 822.37f)
                quadTo(414.75f, 840f, 390f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(570f, 840f)
                quadTo(545.25f, 840f, 527.63f, 822.37f)
                quadTo(510f, 804.75f, 510f, 780f)
                lineTo(510f, 539f)
                quadTo(510f, 514.25f, 527.63f, 496.62f)
                quadTo(545.25f, 479f, 570f, 479f)
                lineTo(780f, 479f)
                quadTo(804.75f, 479f, 822.38f, 496.62f)
                quadTo(840f, 514.25f, 840f, 539f)
                lineTo(840f, 780f)
                quadTo(840f, 804.75f, 822.38f, 822.37f)
                quadTo(804.75f, 840f, 780f, 840f)
                lineTo(570f, 840f)
                close()
                moveTo(570f, 419f)
                quadTo(545.25f, 419f, 527.63f, 401.37f)
                quadTo(510f, 383.75f, 510f, 359f)
                lineTo(510f, 180f)
                quadTo(510f, 155.25f, 527.63f, 137.62f)
                quadTo(545.25f, 120f, 570f, 120f)
                lineTo(780f, 120f)
                quadTo(804.75f, 120f, 822.38f, 137.62f)
                quadTo(840f, 155.25f, 840f, 180f)
                lineTo(840f, 359f)
                quadTo(840f, 383.75f, 822.38f, 401.37f)
                quadTo(804.75f, 419f, 780f, 419f)
                lineTo(570f, 419f)
                close()
            }
        }.build()
        return _SpaceDashboard!!
    }

@Suppress("ObjectPropertyName")
private var _SpaceDashboard: ImageVector? = null

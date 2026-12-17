package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SpaceDashboard2: ImageVector
    get() {
        if (_SpaceDashboard2 != null) {
            return _SpaceDashboard2!!
        }
        _SpaceDashboard2 = ImageVector.Builder(
            name = "SpaceDashboard2",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(840f, 840f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                close()
                moveTo(180f, 840f)
                lineTo(470f, 840f)
                quadTo(495f, 840f, 512.5f, 822.5f)
                quadTo(530f, 805f, 530f, 780f)
                lineTo(530f, 180f)
                quadTo(530f, 155f, 512.5f, 137.5f)
                quadTo(495f, 120f, 470f, 120f)
                lineTo(180f, 120f)
                quadTo(155f, 120f, 137.5f, 137.5f)
                quadTo(120f, 155f, 120f, 180f)
                lineTo(120f, 780f)
                quadTo(120f, 805f, 137.5f, 822.5f)
                quadTo(155f, 840f, 180f, 840f)
                close()
                moveTo(650f, 840f)
                lineTo(780f, 840f)
                quadTo(805f, 840f, 822.5f, 822.5f)
                quadTo(840f, 805f, 840f, 780f)
                lineTo(840f, 570f)
                quadTo(840f, 545f, 822.5f, 527.5f)
                quadTo(805f, 510f, 780f, 510f)
                lineTo(650f, 510f)
                quadTo(625f, 510f, 607.5f, 527.5f)
                quadTo(590f, 545f, 590f, 570f)
                lineTo(590f, 780f)
                quadTo(590f, 805f, 607.5f, 822.5f)
                quadTo(625f, 840f, 650f, 840f)
                close()
                moveTo(650f, 450f)
                lineTo(780f, 450f)
                quadTo(805f, 450f, 822.5f, 432.5f)
                quadTo(840f, 415f, 840f, 390f)
                lineTo(840f, 180f)
                quadTo(840f, 155f, 822.5f, 137.5f)
                quadTo(805f, 120f, 780f, 120f)
                lineTo(650f, 120f)
                quadTo(625f, 120f, 607.5f, 137.5f)
                quadTo(590f, 155f, 590f, 180f)
                lineTo(590f, 390f)
                quadTo(590f, 415f, 607.5f, 432.5f)
                quadTo(625f, 450f, 650f, 450f)
                close()
            }
        }.build()
        return _SpaceDashboard2!!
    }

@Suppress("ObjectPropertyName")
private var _SpaceDashboard2: ImageVector? = null

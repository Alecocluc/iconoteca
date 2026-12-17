package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.GridView: ImageVector
    get() {
        if (_GridView != null) {
            return _GridView!!
        }
        _GridView = ImageVector.Builder(
            name = "GridView",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 450f)
                quadTo(155.25f, 450f, 137.63f, 432.37f)
                quadTo(120f, 414.75f, 120f, 390f)
                lineTo(120f, 180f)
                quadTo(120f, 155.25f, 137.63f, 137.62f)
                quadTo(155.25f, 120f, 180f, 120f)
                lineTo(390f, 120f)
                quadTo(414.75f, 120f, 432.38f, 137.62f)
                quadTo(450f, 155.25f, 450f, 180f)
                lineTo(450f, 390f)
                quadTo(450f, 414.75f, 432.38f, 432.37f)
                quadTo(414.75f, 450f, 390f, 450f)
                lineTo(180f, 450f)
                close()
                moveTo(180f, 840f)
                quadTo(155.25f, 840f, 137.63f, 822.37f)
                quadTo(120f, 804.75f, 120f, 780f)
                lineTo(120f, 570f)
                quadTo(120f, 545.25f, 137.63f, 527.62f)
                quadTo(155.25f, 510f, 180f, 510f)
                lineTo(390f, 510f)
                quadTo(414.75f, 510f, 432.38f, 527.62f)
                quadTo(450f, 545.25f, 450f, 570f)
                lineTo(450f, 780f)
                quadTo(450f, 804.75f, 432.38f, 822.37f)
                quadTo(414.75f, 840f, 390f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(570f, 450f)
                quadTo(545.25f, 450f, 527.63f, 432.37f)
                quadTo(510f, 414.75f, 510f, 390f)
                lineTo(510f, 180f)
                quadTo(510f, 155.25f, 527.63f, 137.62f)
                quadTo(545.25f, 120f, 570f, 120f)
                lineTo(780f, 120f)
                quadTo(804.75f, 120f, 822.38f, 137.62f)
                quadTo(840f, 155.25f, 840f, 180f)
                lineTo(840f, 390f)
                quadTo(840f, 414.75f, 822.38f, 432.37f)
                quadTo(804.75f, 450f, 780f, 450f)
                lineTo(570f, 450f)
                close()
                moveTo(570f, 840f)
                quadTo(545.25f, 840f, 527.63f, 822.37f)
                quadTo(510f, 804.75f, 510f, 780f)
                lineTo(510f, 570f)
                quadTo(510f, 545.25f, 527.63f, 527.62f)
                quadTo(545.25f, 510f, 570f, 510f)
                lineTo(780f, 510f)
                quadTo(804.75f, 510f, 822.38f, 527.62f)
                quadTo(840f, 545.25f, 840f, 570f)
                lineTo(840f, 780f)
                quadTo(840f, 804.75f, 822.38f, 822.37f)
                quadTo(804.75f, 840f, 780f, 840f)
                lineTo(570f, 840f)
                close()
                moveTo(180f, 390f)
                lineTo(390f, 390f)
                lineTo(390f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 390f)
                close()
                moveTo(570f, 390f)
                lineTo(780f, 390f)
                lineTo(780f, 180f)
                lineTo(570f, 180f)
                lineTo(570f, 390f)
                close()
                moveTo(570f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 570f)
                lineTo(570f, 570f)
                lineTo(570f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(390f, 780f)
                lineTo(390f, 570f)
                lineTo(180f, 570f)
                lineTo(180f, 780f)
                close()
                moveTo(570f, 390f)
                close()
                moveTo(570f, 570f)
                close()
                moveTo(390f, 570f)
                close()
                moveTo(390f, 390f)
                close()
            }
        }.build()
        return _GridView!!
    }

@Suppress("ObjectPropertyName")
private var _GridView: ImageVector? = null

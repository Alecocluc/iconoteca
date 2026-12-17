package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ViewStream: ImageVector
    get() {
        if (_ViewStream != null) {
            return _ViewStream!!
        }
        _ViewStream = ImageVector.Builder(
            name = "ViewStream",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 760f)
                quadTo(155.25f, 760f, 137.63f, 742.37f)
                quadTo(120f, 724.75f, 120f, 700f)
                lineTo(120f, 570f)
                quadTo(120f, 545.25f, 137.63f, 527.62f)
                quadTo(155.25f, 510f, 180f, 510f)
                lineTo(780f, 510f)
                quadTo(804.75f, 510f, 822.38f, 527.62f)
                quadTo(840f, 545.25f, 840f, 570f)
                lineTo(840f, 700f)
                quadTo(840f, 724.75f, 822.38f, 742.37f)
                quadTo(804.75f, 760f, 780f, 760f)
                lineTo(180f, 760f)
                close()
                moveTo(180f, 450f)
                quadTo(155.25f, 450f, 137.63f, 432.37f)
                quadTo(120f, 414.75f, 120f, 390f)
                lineTo(120f, 260f)
                quadTo(120f, 235.25f, 137.63f, 217.62f)
                quadTo(155.25f, 200f, 180f, 200f)
                lineTo(780f, 200f)
                quadTo(804.75f, 200f, 822.38f, 217.62f)
                quadTo(840f, 235.25f, 840f, 260f)
                lineTo(840f, 390f)
                quadTo(840f, 414.75f, 822.38f, 432.37f)
                quadTo(804.75f, 450f, 780f, 450f)
                lineTo(180f, 450f)
                close()
            }
        }.build()
        return _ViewStream!!
    }

@Suppress("ObjectPropertyName")
private var _ViewStream: ImageVector? = null

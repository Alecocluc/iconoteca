package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AlignVerticalCenter: ImageVector
    get() {
        if (_AlignVerticalCenter != null) {
            return _AlignVerticalCenter!!
        }
        _AlignVerticalCenter = ImageVector.Builder(
            name = "AlignVerticalCenter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(290f, 840f)
                lineTo(290f, 510f)
                lineTo(80f, 510f)
                lineTo(80f, 450f)
                lineTo(290f, 450f)
                lineTo(290f, 120f)
                lineTo(390f, 120f)
                lineTo(390f, 450f)
                lineTo(570f, 450f)
                lineTo(570f, 240f)
                lineTo(670f, 240f)
                lineTo(670f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 510f)
                lineTo(670f, 510f)
                lineTo(670f, 720f)
                lineTo(570f, 720f)
                lineTo(570f, 510f)
                lineTo(390f, 510f)
                lineTo(390f, 840f)
                lineTo(290f, 840f)
                close()
            }
        }.build()
        return _AlignVerticalCenter!!
    }

@Suppress("ObjectPropertyName")
private var _AlignVerticalCenter: ImageVector? = null

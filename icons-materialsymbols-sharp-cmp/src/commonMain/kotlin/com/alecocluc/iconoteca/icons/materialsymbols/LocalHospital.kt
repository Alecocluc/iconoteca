package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.LocalHospital: ImageVector
    get() {
        if (_LocalHospital != null) {
            return _LocalHospital!!
        }
        _LocalHospital = ImageVector.Builder(
            name = "LocalHospital",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(435f, 681f)
                lineTo(525f, 681f)
                lineTo(525f, 525f)
                lineTo(681f, 525f)
                lineTo(681f, 435f)
                lineTo(525f, 435f)
                lineTo(525f, 279f)
                lineTo(435f, 279f)
                lineTo(435f, 435f)
                lineTo(279f, 435f)
                lineTo(279f, 525f)
                lineTo(435f, 525f)
                lineTo(435f, 681f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _LocalHospital!!
    }

@Suppress("ObjectPropertyName")
private var _LocalHospital: ImageVector? = null

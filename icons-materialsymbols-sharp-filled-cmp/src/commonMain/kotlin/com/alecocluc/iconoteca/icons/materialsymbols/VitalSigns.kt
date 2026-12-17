package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.VitalSigns: ImageVector
    get() {
        if (_VitalSigns != null) {
            return _VitalSigns!!
        }
        _VitalSigns = ImageVector.Builder(
            name = "VitalSigns",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(48f, 510f)
                lineTo(48f, 450f)
                lineTo(261f, 450f)
                lineTo(363f, 691f)
                lineTo(595f, 112f)
                lineTo(741f, 450f)
                lineTo(912f, 450f)
                lineTo(912f, 510f)
                lineTo(699f, 510f)
                lineTo(597f, 271f)
                lineTo(364f, 850f)
                lineTo(219f, 510f)
                lineTo(48f, 510f)
                close()
            }
        }.build()
        return _VitalSigns!!
    }

@Suppress("ObjectPropertyName")
private var _VitalSigns: ImageVector? = null

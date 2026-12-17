package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.VitalSigns: ImageVector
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
                moveTo(334f, 761f)
                quadTo(321f, 752f, 316f, 738f)
                lineTo(219f, 510f)
                lineTo(48f, 510f)
                lineTo(48f, 450f)
                lineTo(261f, 450f)
                lineTo(363f, 691f)
                lineTo(550f, 224f)
                quadTo(555f, 210f, 568f, 201f)
                quadTo(581f, 192f, 597f, 192f)
                quadTo(613f, 192f, 626f, 201f)
                quadTo(639f, 210f, 644f, 224f)
                lineTo(741f, 450f)
                lineTo(912f, 450f)
                lineTo(912f, 510f)
                lineTo(699f, 510f)
                lineTo(597f, 271f)
                lineTo(410f, 738f)
                quadTo(405f, 752f, 392f, 761f)
                quadTo(379f, 770f, 363f, 770f)
                quadTo(347f, 770f, 334f, 761f)
                close()
            }
        }.build()
        return _VitalSigns!!
    }

@Suppress("ObjectPropertyName")
private var _VitalSigns: ImageVector? = null

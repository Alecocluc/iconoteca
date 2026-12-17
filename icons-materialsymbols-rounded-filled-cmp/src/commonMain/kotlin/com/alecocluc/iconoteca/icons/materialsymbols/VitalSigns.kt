package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.VitalSigns: ImageVector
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
                lineTo(78f, 510f)
                quadTo(65f, 510f, 56.5f, 501.5f)
                quadTo(48f, 493f, 48f, 480f)
                quadTo(48f, 467f, 56.5f, 458.5f)
                quadTo(65f, 450f, 78f, 450f)
                lineTo(241f, 450f)
                quadTo(250f, 450f, 257f, 455f)
                quadTo(264f, 460f, 268f, 468f)
                lineTo(363f, 691f)
                lineTo(550f, 224f)
                quadTo(555f, 210f, 568f, 201f)
                quadTo(581f, 192f, 597f, 192f)
                quadTo(613f, 192f, 626f, 201f)
                quadTo(639f, 210f, 644f, 224f)
                lineTo(741f, 450f)
                lineTo(882f, 450f)
                quadTo(895f, 450f, 903.5f, 458.5f)
                quadTo(912f, 467f, 912f, 480f)
                quadTo(912f, 493f, 903.5f, 501.5f)
                quadTo(895f, 510f, 882f, 510f)
                lineTo(719f, 510f)
                quadTo(710f, 510f, 703f, 505f)
                quadTo(696f, 500f, 692f, 492f)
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

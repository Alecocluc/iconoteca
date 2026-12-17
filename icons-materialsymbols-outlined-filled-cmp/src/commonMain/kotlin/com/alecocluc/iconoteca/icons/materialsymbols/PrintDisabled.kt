package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PrintDisabled: ImageVector
    get() {
        if (_PrintDisabled != null) {
            return _PrintDisabled!!
        }
        _PrintDisabled = ImageVector.Builder(
            name = "PrintDisabled",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(813f, 899f)
                lineTo(718f, 804f)
                lineTo(718f, 840f)
                lineTo(242f, 840f)
                lineTo(242f, 664f)
                lineTo(80f, 664f)
                lineTo(80f, 418f)
                quadTo(80f, 373f, 110.5f, 342.5f)
                quadTo(141f, 312f, 186f, 312f)
                lineTo(226f, 312f)
                lineTo(61f, 147f)
                lineTo(104f, 104f)
                lineTo(856f, 856f)
                lineTo(813f, 899f)
                close()
                moveTo(302f, 780f)
                lineTo(658f, 780f)
                lineTo(658f, 744f)
                lineTo(502f, 588f)
                lineTo(302f, 588f)
                lineTo(302f, 780f)
                close()
                moveTo(750f, 664f)
                lineTo(398f, 312f)
                lineTo(774f, 312f)
                quadTo(819f, 312f, 849.5f, 342.5f)
                quadTo(880f, 373f, 880f, 418f)
                lineTo(880f, 664f)
                lineTo(750f, 664f)
                close()
                moveTo(658f, 282f)
                lineTo(368f, 282f)
                lineTo(206f, 120f)
                lineTo(718f, 120f)
                lineTo(718f, 282f)
                lineTo(658f, 282f)
                close()
                moveTo(739f, 467f)
                quadTo(751f, 467f, 760f, 458f)
                quadTo(769f, 449f, 769f, 437f)
                quadTo(769f, 425f, 760f, 416f)
                quadTo(751f, 407f, 739f, 407f)
                quadTo(727f, 407f, 718f, 416f)
                quadTo(709f, 425f, 709f, 437f)
                quadTo(709f, 449f, 718f, 458f)
                quadTo(727f, 467f, 739f, 467f)
                close()
            }
        }.build()
        return _PrintDisabled!!
    }

@Suppress("ObjectPropertyName")
private var _PrintDisabled: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PrintDisabled: ImageVector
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
                moveTo(792f, 877f)
                lineTo(658f, 744f)
                lineTo(718f, 744f)
                lineTo(718f, 780f)
                quadTo(718f, 804.75f, 700.38f, 822.37f)
                quadTo(682.75f, 840f, 658f, 840f)
                lineTo(302f, 840f)
                quadTo(277.25f, 840f, 259.63f, 822.37f)
                quadTo(242f, 804.75f, 242f, 780f)
                lineTo(242f, 664f)
                lineTo(140f, 664f)
                quadTo(115.25f, 664f, 97.63f, 646.37f)
                quadTo(80f, 628.75f, 80f, 604f)
                lineTo(80f, 418f)
                quadTo(80f, 372.95f, 110.5f, 342.47f)
                quadTo(141f, 312f, 186f, 312f)
                lineTo(226f, 312f)
                lineTo(82f, 168f)
                quadTo(73f, 158.93f, 73f, 146.47f)
                quadTo(73f, 134f, 82.05f, 125f)
                quadTo(91.11f, 116f, 103.55f, 116f)
                quadTo(116f, 116f, 125f, 125f)
                lineTo(835f, 835f)
                quadTo(844f, 844f, 844f, 856f)
                quadTo(844f, 868f, 834.95f, 877f)
                quadTo(825.89f, 886f, 813.45f, 886f)
                quadTo(801f, 886f, 792f, 877f)
                close()
                moveTo(302f, 780f)
                lineTo(658f, 780f)
                lineTo(658f, 744f)
                lineTo(502f, 588f)
                lineTo(302f, 588f)
                lineTo(302f, 780f)
                close()
                moveTo(398f, 312f)
                lineTo(774f, 312f)
                quadTo(819f, 312f, 849.5f, 342.5f)
                quadTo(880f, 373f, 880f, 418f)
                lineTo(880f, 604f)
                quadTo(880f, 633f, 857.5f, 651f)
                quadTo(835f, 669f, 803f, 669f)
                quadTo(781.32f, 669f, 758.66f, 659.5f)
                quadTo(736f, 650f, 716f, 630f)
                lineTo(398f, 312f)
                close()
                moveTo(368f, 282f)
                lineTo(257f, 171f)
                quadTo(243f, 157f, 250.66f, 138.5f)
                quadTo(258.31f, 120f, 278f, 120f)
                lineTo(658f, 120f)
                quadTo(682.75f, 120f, 700.38f, 137.62f)
                quadTo(718f, 155.25f, 718f, 180f)
                lineTo(718f, 252f)
                quadTo(718f, 264.75f, 709.38f, 273.37f)
                quadTo(700.75f, 282f, 688f, 282f)
                lineTo(368f, 282f)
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

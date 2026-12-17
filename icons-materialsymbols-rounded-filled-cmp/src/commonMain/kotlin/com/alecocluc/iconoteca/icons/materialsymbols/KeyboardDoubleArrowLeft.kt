package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.KeyboardDoubleArrowLeft: ImageVector
    get() {
        if (_KeyboardDoubleArrowLeft != null) {
            return _KeyboardDoubleArrowLeft!!
        }
        _KeyboardDoubleArrowLeft = ImageVector.Builder(
            name = "KeyboardDoubleArrowLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(297f, 479f)
                lineTo(474f, 656f)
                quadTo(483f, 665f, 483f, 677f)
                quadTo(483f, 689f, 474f, 698f)
                quadTo(465f, 707f, 453f, 707f)
                quadTo(441f, 707f, 432f, 698f)
                lineTo(234f, 500f)
                quadTo(229f, 495f, 227f, 490f)
                quadTo(225f, 485f, 225f, 479f)
                quadTo(225f, 473f, 227f, 468f)
                quadTo(229f, 463f, 234f, 458f)
                lineTo(432f, 260f)
                quadTo(441f, 251f, 453f, 251f)
                quadTo(465f, 251f, 474f, 260f)
                quadTo(483f, 269f, 483f, 281f)
                quadTo(483f, 293f, 474f, 302f)
                lineTo(297f, 479f)
                close()
                moveTo(550f, 479f)
                lineTo(727f, 656f)
                quadTo(736f, 665f, 736f, 677f)
                quadTo(736f, 689f, 727f, 698f)
                quadTo(718f, 707f, 706f, 707f)
                quadTo(694f, 707f, 685f, 698f)
                lineTo(487f, 500f)
                quadTo(482f, 495f, 480f, 490f)
                quadTo(478f, 485f, 478f, 479f)
                quadTo(478f, 473f, 480f, 468f)
                quadTo(482f, 463f, 487f, 458f)
                lineTo(685f, 260f)
                quadTo(694f, 251f, 706f, 251f)
                quadTo(718f, 251f, 727f, 260f)
                quadTo(736f, 269f, 736f, 281f)
                quadTo(736f, 293f, 727f, 302f)
                lineTo(550f, 479f)
                close()
            }
        }.build()
        return _KeyboardDoubleArrowLeft!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardDoubleArrowLeft: ImageVector? = null

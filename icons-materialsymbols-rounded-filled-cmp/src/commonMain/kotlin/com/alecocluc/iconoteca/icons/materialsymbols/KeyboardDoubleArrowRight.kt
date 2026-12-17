package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.KeyboardDoubleArrowRight: ImageVector
    get() {
        if (_KeyboardDoubleArrowRight != null) {
            return _KeyboardDoubleArrowRight!!
        }
        _KeyboardDoubleArrowRight = ImageVector.Builder(
            name = "KeyboardDoubleArrowRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(411f, 479f)
                lineTo(234f, 302f)
                quadTo(225f, 293f, 225f, 281f)
                quadTo(225f, 269f, 234f, 260f)
                quadTo(243f, 251f, 255f, 251f)
                quadTo(267f, 251f, 276f, 260f)
                lineTo(474f, 458f)
                quadTo(479f, 463f, 481f, 468f)
                quadTo(483f, 473f, 483f, 479f)
                quadTo(483f, 485f, 481f, 490f)
                quadTo(479f, 495f, 474f, 500f)
                lineTo(276f, 698f)
                quadTo(267f, 707f, 255f, 707f)
                quadTo(243f, 707f, 234f, 698f)
                quadTo(225f, 689f, 225f, 677f)
                quadTo(225f, 665f, 234f, 656f)
                lineTo(411f, 479f)
                close()
                moveTo(664f, 479f)
                lineTo(487f, 302f)
                quadTo(478f, 293f, 478f, 281f)
                quadTo(478f, 269f, 487f, 260f)
                quadTo(496f, 251f, 508f, 251f)
                quadTo(520f, 251f, 529f, 260f)
                lineTo(727f, 458f)
                quadTo(732f, 463f, 734f, 468f)
                quadTo(736f, 473f, 736f, 479f)
                quadTo(736f, 485f, 734f, 490f)
                quadTo(732f, 495f, 727f, 500f)
                lineTo(529f, 698f)
                quadTo(520f, 707f, 508f, 707f)
                quadTo(496f, 707f, 487f, 698f)
                quadTo(478f, 689f, 478f, 677f)
                quadTo(478f, 665f, 487f, 656f)
                lineTo(664f, 479f)
                close()
            }
        }.build()
        return _KeyboardDoubleArrowRight!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardDoubleArrowRight: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.UTurnLeft: ImageVector
    get() {
        if (_UTurnLeft != null) {
            return _UTurnLeft!!
        }
        _UTurnLeft = ImageVector.Builder(
            name = "UTurnLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(271f, 668f)
                quadTo(266f, 666f, 261f, 661f)
                lineTo(141f, 541f)
                quadTo(132f, 532f, 132f, 520f)
                quadTo(132f, 508f, 141f, 499f)
                quadTo(150f, 490f, 162f, 490f)
                quadTo(174f, 490f, 183f, 499f)
                lineTo(252f, 568f)
                lineTo(252f, 354f)
                quadTo(252f, 257f, 320.5f, 188.5f)
                quadTo(389f, 120f, 486f, 120f)
                quadTo(583f, 120f, 651.5f, 188.5f)
                quadTo(720f, 257f, 720f, 354f)
                lineTo(720f, 810f)
                quadTo(720f, 823f, 711.5f, 831.5f)
                quadTo(703f, 840f, 690f, 840f)
                quadTo(677f, 840f, 668.5f, 831.5f)
                quadTo(660f, 823f, 660f, 810f)
                lineTo(660f, 354f)
                quadTo(660f, 282f, 609f, 231f)
                quadTo(558f, 180f, 486f, 180f)
                quadTo(414f, 180f, 363f, 231f)
                quadTo(312f, 282f, 312f, 354f)
                lineTo(312f, 568f)
                lineTo(381f, 499f)
                quadTo(390f, 490f, 402f, 490f)
                quadTo(414f, 490f, 423f, 499f)
                quadTo(432f, 508f, 432f, 520f)
                quadTo(432f, 532f, 423f, 541f)
                lineTo(303f, 661f)
                quadTo(298f, 666f, 293f, 668f)
                quadTo(288f, 670f, 282f, 670f)
                quadTo(276f, 670f, 271f, 668f)
                close()
            }
        }.build()
        return _UTurnLeft!!
    }

@Suppress("ObjectPropertyName")
private var _UTurnLeft: ImageVector? = null

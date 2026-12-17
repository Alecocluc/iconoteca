package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.UTurnRight: ImageVector
    get() {
        if (_UTurnRight != null) {
            return _UTurnRight!!
        }
        _UTurnRight = ImageVector.Builder(
            name = "UTurnRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260.5f, 831.5f)
                quadTo(252f, 823f, 252f, 810f)
                lineTo(252f, 354f)
                quadTo(252f, 257f, 320.5f, 188.5f)
                quadTo(389f, 120f, 486f, 120f)
                quadTo(583f, 120f, 651.5f, 188.5f)
                quadTo(720f, 257f, 720f, 354f)
                lineTo(720f, 568f)
                lineTo(789f, 499f)
                quadTo(798f, 490f, 810f, 490f)
                quadTo(822f, 490f, 831f, 499f)
                quadTo(840f, 508f, 840f, 520f)
                quadTo(840f, 532f, 831f, 541f)
                lineTo(711f, 661f)
                quadTo(706f, 666f, 701f, 668f)
                quadTo(696f, 670f, 690f, 670f)
                quadTo(684f, 670f, 679f, 668f)
                quadTo(674f, 666f, 669f, 661f)
                lineTo(549f, 541f)
                quadTo(540f, 532f, 540f, 520f)
                quadTo(540f, 508f, 549f, 499f)
                quadTo(558f, 490f, 570f, 490f)
                quadTo(582f, 490f, 591f, 499f)
                lineTo(660f, 568f)
                lineTo(660f, 354f)
                quadTo(660f, 282f, 609f, 231f)
                quadTo(558f, 180f, 486f, 180f)
                quadTo(414f, 180f, 363f, 231f)
                quadTo(312f, 282f, 312f, 354f)
                lineTo(312f, 810f)
                quadTo(312f, 823f, 303.5f, 831.5f)
                quadTo(295f, 840f, 282f, 840f)
                quadTo(269f, 840f, 260.5f, 831.5f)
                close()
            }
        }.build()
        return _UTurnRight!!
    }

@Suppress("ObjectPropertyName")
private var _UTurnRight: ImageVector? = null

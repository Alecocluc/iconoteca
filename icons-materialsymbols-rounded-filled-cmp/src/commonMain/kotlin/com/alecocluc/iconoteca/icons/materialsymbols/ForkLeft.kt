package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ForkLeft: ImageVector
    get() {
        if (_ForkLeft != null) {
            return _ForkLeft!!
        }
        _ForkLeft = ImageVector.Builder(
            name = "ForkLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(528f, 234f)
                lineTo(459f, 303f)
                quadTo(450f, 312f, 438f, 312f)
                quadTo(426f, 312f, 417f, 303f)
                quadTo(408f, 294f, 408f, 282f)
                quadTo(408f, 270f, 417f, 261f)
                lineTo(537f, 141f)
                quadTo(546f, 132f, 558f, 132f)
                quadTo(570f, 132f, 579f, 141f)
                lineTo(699f, 261f)
                quadTo(708f, 270f, 708f, 282f)
                quadTo(708f, 294f, 699f, 303f)
                quadTo(690f, 312f, 678f, 312f)
                quadTo(666f, 312f, 657f, 303f)
                lineTo(588f, 234f)
                lineTo(588f, 810f)
                quadTo(588f, 823f, 579.5f, 831.5f)
                quadTo(571f, 840f, 558f, 840f)
                quadTo(545f, 840f, 536.5f, 831.5f)
                quadTo(528f, 823f, 528f, 810f)
                lineTo(528f, 670f)
                quadTo(509f, 607f, 461.5f, 573f)
                quadTo(414f, 539f, 357f, 539f)
                quadTo(334f, 539f, 312f, 542f)
                quadTo(290f, 545f, 274f, 550f)
                lineTo(343f, 619f)
                quadTo(352f, 628f, 352f, 640f)
                quadTo(352f, 652f, 343f, 661f)
                quadTo(334f, 670f, 322f, 670f)
                quadTo(310f, 670f, 301f, 661f)
                lineTo(181f, 541f)
                quadTo(172f, 532f, 172f, 520f)
                quadTo(172f, 508f, 181f, 499f)
                lineTo(301f, 379f)
                quadTo(310f, 370f, 322f, 370f)
                quadTo(334f, 370f, 343f, 379f)
                quadTo(352f, 388f, 352f, 400f)
                quadTo(352f, 412f, 343f, 421f)
                lineTo(274f, 490f)
                quadTo(293f, 485f, 315f, 482f)
                quadTo(337f, 479f, 353f, 479f)
                quadTo(415f, 479f, 456.5f, 500f)
                quadTo(498f, 521f, 528f, 554f)
                lineTo(528f, 234f)
                close()
            }
        }.build()
        return _ForkLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ForkLeft: ImageVector? = null

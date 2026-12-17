package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ResetImage: ImageVector
    get() {
        if (_ResetImage != null) {
            return _ResetImage!!
        }
        _ResetImage = ImageVector.Builder(
            name = "ResetImage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(320f, 380f)
                lineTo(150f, 380f)
                quadTo(137f, 380f, 128.5f, 371.5f)
                quadTo(120f, 363f, 120f, 350f)
                lineTo(120f, 180f)
                quadTo(120f, 167f, 128.5f, 158.5f)
                quadTo(137f, 150f, 150f, 150f)
                quadTo(163f, 150f, 171.5f, 158.5f)
                quadTo(180f, 167f, 180f, 180f)
                lineTo(180f, 281f)
                quadTo(228f, 208f, 307f, 164f)
                quadTo(386f, 120f, 480f, 120f)
                quadTo(593f, 120f, 682f, 180.5f)
                quadTo(771f, 241f, 812f, 332f)
                quadTo(817f, 343f, 812.5f, 355f)
                quadTo(808f, 367f, 797f, 372f)
                quadTo(786f, 377f, 774f, 372.5f)
                quadTo(762f, 368f, 757f, 357f)
                quadTo(723f, 282f, 648.5f, 231f)
                quadTo(574f, 180f, 480f, 180f)
                quadTo(399f, 180f, 332.5f, 218.5f)
                quadTo(266f, 257f, 226f, 320f)
                lineTo(320f, 320f)
                quadTo(333f, 320f, 341.5f, 328.5f)
                quadTo(350f, 337f, 350f, 350f)
                quadTo(350f, 363f, 341.5f, 371.5f)
                quadTo(333f, 380f, 320f, 380f)
                close()
                moveTo(266f, 723f)
                lineTo(695f, 723f)
                quadTo(704f, 723f, 708f, 715f)
                quadTo(712f, 707f, 707f, 699f)
                lineTo(590f, 543f)
                quadTo(585f, 537f, 578f, 537f)
                quadTo(571f, 537f, 566f, 543f)
                lineTo(446f, 698f)
                lineTo(365f, 587f)
                quadTo(360f, 581f, 353f, 581f)
                quadTo(346f, 581f, 341f, 587f)
                lineTo(255f, 699f)
                quadTo(249f, 707f, 253f, 715f)
                quadTo(257f, 723f, 266f, 723f)
                close()
                moveTo(180f, 880f)
                quadTo(155f, 880f, 137.5f, 862.5f)
                quadTo(120f, 845f, 120f, 820f)
                lineTo(120f, 490f)
                quadTo(120f, 477f, 128.5f, 468.5f)
                quadTo(137f, 460f, 150f, 460f)
                quadTo(163f, 460f, 171.5f, 468.5f)
                quadTo(180f, 477f, 180f, 490f)
                lineTo(180f, 820f)
                lineTo(780f, 820f)
                lineTo(780f, 490f)
                quadTo(780f, 477f, 788.5f, 468.5f)
                quadTo(797f, 460f, 810f, 460f)
                quadTo(823f, 460f, 831.5f, 468.5f)
                quadTo(840f, 477f, 840f, 490f)
                lineTo(840f, 820f)
                quadTo(840f, 845f, 822.5f, 862.5f)
                quadTo(805f, 880f, 780f, 880f)
                lineTo(180f, 880f)
                close()
            }
        }.build()
        return _ResetImage!!
    }

@Suppress("ObjectPropertyName")
private var _ResetImage: ImageVector? = null

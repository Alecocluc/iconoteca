package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Falling: ImageVector
    get() {
        if (_Falling != null) {
            return _Falling!!
        }
        _Falling = ImageVector.Builder(
            name = "Falling",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(503f, 718f)
                lineTo(375f, 621f)
                quadTo(367f, 614f, 360.5f, 606f)
                quadTo(354f, 598f, 352f, 587f)
                lineTo(302f, 368f)
                lineTo(197f, 458f)
                lineTo(222f, 576f)
                quadTo(224f, 589f, 217.5f, 599.5f)
                quadTo(211f, 610f, 198f, 612f)
                quadTo(185f, 614f, 174.5f, 607.5f)
                quadTo(164f, 601f, 162f, 588f)
                lineTo(138f, 471f)
                quadTo(135f, 455f, 140f, 440.5f)
                quadTo(145f, 426f, 157f, 415f)
                lineTo(305f, 283f)
                quadTo(326f, 264f, 354f, 268f)
                quadTo(382f, 272f, 409f, 283f)
                quadTo(443f, 297f, 479f, 303.5f)
                quadTo(515f, 310f, 551f, 305f)
                quadTo(577f, 301f, 599f, 290f)
                quadTo(621f, 279f, 642f, 264f)
                quadTo(653f, 256f, 665.5f, 257f)
                quadTo(678f, 258f, 686f, 268f)
                quadTo(694f, 278f, 692.5f, 290f)
                quadTo(691f, 302f, 680f, 310f)
                quadTo(658f, 326f, 635.5f, 338.5f)
                quadTo(613f, 351f, 587f, 359f)
                quadTo(552f, 369f, 515f, 367f)
                quadTo(478f, 365f, 443f, 356f)
                lineTo(476f, 506f)
                lineTo(605f, 481f)
                quadTo(617f, 479f, 628.5f, 481.5f)
                quadTo(640f, 484f, 650f, 491f)
                lineTo(801f, 598f)
                quadTo(812f, 606f, 813.5f, 618f)
                quadTo(815f, 630f, 807f, 641f)
                quadTo(799f, 651f, 787.5f, 653f)
                quadTo(776f, 655f, 766f, 648f)
                lineTo(622f, 547f)
                lineTo(452f, 581f)
                lineTo(543f, 648f)
                quadTo(557f, 659f, 563f, 674.5f)
                quadTo(569f, 690f, 566f, 707f)
                lineTo(537f, 868f)
                quadTo(535f, 881f, 524.5f, 887.5f)
                quadTo(514f, 894f, 501f, 892f)
                quadTo(488f, 890f, 481.5f, 879.5f)
                quadTo(475f, 869f, 477f, 856f)
                lineTo(503f, 718f)
                close()
                moveTo(270.5f, 179.5f)
                quadTo(250f, 159f, 250f, 130f)
                quadTo(250f, 101f, 270.5f, 80.5f)
                quadTo(291f, 60f, 320f, 60f)
                quadTo(349f, 60f, 369.5f, 80.5f)
                quadTo(390f, 101f, 390f, 130f)
                quadTo(390f, 159f, 369.5f, 179.5f)
                quadTo(349f, 200f, 320f, 200f)
                quadTo(291f, 200f, 270.5f, 179.5f)
                close()
            }
        }.build()
        return _Falling!!
    }

@Suppress("ObjectPropertyName")
private var _Falling: ImageVector? = null

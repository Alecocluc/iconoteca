package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Falling: ImageVector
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
                moveTo(532f, 898f)
                lineTo(472f, 886f)
                lineTo(503f, 718f)
                lineTo(357f, 608f)
                lineTo(302f, 368f)
                lineTo(197f, 458f)
                lineTo(228f, 606f)
                lineTo(168f, 618f)
                lineTo(131f, 438f)
                lineTo(305f, 283f)
                quadTo(326f, 264f, 354f, 268f)
                quadTo(382f, 272f, 409f, 283f)
                quadTo(443f, 297f, 479f, 303.5f)
                quadTo(515f, 310f, 551f, 305f)
                quadTo(584f, 300f, 612.5f, 282.5f)
                quadTo(641f, 265f, 667f, 244f)
                lineTo(705f, 291f)
                quadTo(678f, 312f, 649f, 331f)
                quadTo(620f, 350f, 587f, 359f)
                quadTo(552f, 369f, 515f, 367f)
                quadTo(478f, 365f, 443f, 356f)
                lineTo(476f, 506f)
                lineTo(630f, 477f)
                lineTo(826f, 616f)
                lineTo(790f, 664f)
                lineTo(622f, 547f)
                lineTo(452f, 581f)
                lineTo(573f, 670f)
                lineTo(532f, 898f)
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

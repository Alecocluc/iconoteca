package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.CheckCircleUnread: ImageVector
    get() {
        if (_CheckCircleUnread != null) {
            return _CheckCircleUnread!!
        }
        _CheckCircleUnread = ImageVector.Builder(
            name = "CheckCircleUnread",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(324f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197f, 197f)
                quadTo(251f, 143f, 324f, 111.5f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(509f, 80f, 537f, 84f)
                quadTo(565f, 88f, 591f, 96f)
                quadTo(603f, 100f, 608.5f, 112f)
                quadTo(614f, 124f, 609f, 136f)
                quadTo(604f, 149f, 602f, 162.5f)
                quadTo(600f, 176f, 600f, 190f)
                quadTo(600f, 232f, 618f, 267f)
                quadTo(636f, 302f, 667f, 325f)
                lineTo(421f, 571f)
                lineTo(323f, 473f)
                quadTo(314f, 464f, 301f, 464f)
                quadTo(288f, 464f, 278f, 474f)
                quadTo(269f, 483f, 269f, 496f)
                quadTo(269f, 509f, 278f, 518f)
                lineTo(400f, 641f)
                quadTo(409f, 650f, 421f, 650f)
                quadTo(433f, 650f, 442f, 641f)
                lineTo(728f, 355f)
                quadTo(738f, 357f, 748.5f, 358.5f)
                quadTo(759f, 360f, 770f, 360f)
                quadTo(784f, 360f, 797.5f, 358f)
                quadTo(811f, 356f, 824f, 351f)
                quadTo(837f, 346f, 848.5f, 351.5f)
                quadTo(860f, 357f, 864f, 369f)
                quadTo(872f, 395f, 876f, 423f)
                quadTo(880f, 451f, 880f, 480f)
                quadTo(880f, 563f, 848.5f, 636f)
                quadTo(817f, 709f, 763f, 763f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                quadTo(397f, 880f, 324f, 848.5f)
                close()
                moveTo(692f, 268f)
                quadTo(660f, 236f, 660f, 190f)
                quadTo(660f, 144f, 692f, 112f)
                quadTo(724f, 80f, 770f, 80f)
                quadTo(816f, 80f, 848f, 112f)
                quadTo(880f, 144f, 880f, 190f)
                quadTo(880f, 236f, 848f, 268f)
                quadTo(816f, 300f, 770f, 300f)
                quadTo(724f, 300f, 692f, 268f)
                close()
            }
        }.build()
        return _CheckCircleUnread!!
    }

@Suppress("ObjectPropertyName")
private var _CheckCircleUnread: ImageVector? = null

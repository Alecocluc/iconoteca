package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SwipeVertical: ImageVector
    get() {
        if (_SwipeVertical != null) {
            return _SwipeVertical!!
        }
        _SwipeVertical = ImageVector.Builder(
            name = "SwipeVertical",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 840f)
                lineTo(173f, 840f)
                quadTo(111f, 762f, 75.5f, 671f)
                quadTo(40f, 580f, 40f, 480f)
                quadTo(40f, 380f, 75.5f, 289f)
                quadTo(111f, 198f, 173f, 120f)
                lineTo(80f, 120f)
                lineTo(80f, 80f)
                lineTo(260f, 80f)
                lineTo(260f, 260f)
                lineTo(220f, 260f)
                lineTo(220f, 127f)
                quadTo(155f, 202f, 117.5f, 291.5f)
                quadTo(80f, 381f, 80f, 480f)
                quadTo(80f, 579f, 117.5f, 668.5f)
                quadTo(155f, 758f, 220f, 833f)
                lineTo(220f, 700f)
                lineTo(260f, 700f)
                lineTo(260f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(646f, 834f)
                quadTo(626f, 842f, 604f, 841f)
                quadTo(582f, 840f, 562f, 830f)
                lineTo(295f, 706f)
                lineTo(302f, 680f)
                quadTo(307f, 661f, 321f, 649f)
                quadTo(335f, 637f, 355f, 635f)
                lineTo(454f, 627f)
                lineTo(337f, 307f)
                quadTo(332f, 295f, 337.5f, 284.5f)
                quadTo(343f, 274f, 355f, 269f)
                quadTo(367f, 264f, 378f, 269.5f)
                quadTo(389f, 275f, 394f, 287f)
                lineTo(538f, 681f)
                lineTo(410f, 693f)
                lineTo(588f, 776f)
                quadTo(597f, 780f, 607f, 780f)
                quadTo(617f, 780f, 626f, 777f)
                lineTo(785f, 719f)
                quadTo(824f, 705f, 841.5f, 667.5f)
                quadTo(859f, 630f, 845f, 591f)
                lineTo(783f, 422f)
                quadTo(778f, 410f, 783.5f, 399f)
                quadTo(789f, 388f, 801f, 383f)
                quadTo(813f, 378f, 824f, 383.5f)
                quadTo(835f, 389f, 840f, 401f)
                lineTo(901f, 570f)
                quadTo(924f, 633f, 896.5f, 692.5f)
                quadTo(869f, 752f, 806f, 775f)
                lineTo(646f, 834f)
                close()
                moveTo(563f, 555f)
                lineTo(505f, 395f)
                quadTo(500f, 383f, 505.5f, 372.5f)
                quadTo(511f, 362f, 523f, 357f)
                quadTo(535f, 352f, 545.5f, 357.5f)
                quadTo(556f, 363f, 561f, 375f)
                lineTo(619f, 535f)
                lineTo(563f, 555f)
                close()
                moveTo(681f, 512f)
                lineTo(637f, 390f)
                quadTo(632f, 378f, 637.5f, 367f)
                quadTo(643f, 356f, 655f, 351f)
                quadTo(667f, 346f, 677.5f, 351.5f)
                quadTo(688f, 357f, 693f, 369f)
                lineTo(738f, 492f)
                lineTo(681f, 512f)
                close()
                moveTo(687f, 616f)
                close()
            }
        }.build()
        return _SwipeVertical!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeVertical: ImageVector? = null

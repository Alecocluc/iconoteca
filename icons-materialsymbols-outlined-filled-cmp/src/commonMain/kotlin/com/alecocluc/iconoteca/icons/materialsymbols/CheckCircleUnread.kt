package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.CheckCircleUnread: ImageVector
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
                moveTo(324.12f, 848.5f)
                quadTo(251f, 817f, 197f, 763f)
                quadTo(143f, 709f, 111.5f, 636f)
                quadTo(80f, 563f, 80f, 479.83f)
                quadTo(80f, 396.66f, 111.5f, 324.01f)
                quadTo(143f, 251.35f, 197f, 197.24f)
                quadTo(251f, 143.13f, 324f, 111.57f)
                quadTo(397f, 80f, 480f, 80f)
                quadTo(518.08f, 80f, 553.54f, 86.5f)
                quadTo(589f, 93f, 622f, 106f)
                quadTo(611.38f, 124.71f, 605.69f, 145.85f)
                quadTo(600f, 167f, 600f, 190f)
                quadTo(600f, 232f, 618f, 267f)
                quadTo(636f, 302f, 667f, 325f)
                lineTo(421f, 571f)
                lineTo(301f, 451f)
                lineTo(256f, 496f)
                lineTo(421f, 662f)
                lineTo(728f, 355f)
                quadTo(738f, 357.5f, 748.33f, 358.75f)
                quadTo(758.67f, 360f, 770f, 360f)
                quadTo(793.27f, 360f, 814.14f, 354.5f)
                quadTo(835f, 349f, 854f, 338f)
                quadTo(867f, 371f, 873.5f, 406.46f)
                quadTo(880f, 441.92f, 880f, 480f)
                quadTo(880f, 563f, 848.45f, 636f)
                quadTo(816.9f, 709f, 762.81f, 763f)
                quadTo(708.73f, 817f, 636.11f, 848.5f)
                quadTo(563.5f, 880f, 480.36f, 880f)
                quadTo(397.23f, 880f, 324.12f, 848.5f)
                close()
                moveTo(692f, 267.88f)
                quadTo(660f, 235.76f, 660f, 189.88f)
                quadTo(660f, 144f, 692.12f, 112f)
                quadTo(724.24f, 80f, 770.12f, 80f)
                quadTo(816f, 80f, 848f, 112.12f)
                quadTo(880f, 144.24f, 880f, 190.12f)
                quadTo(880f, 236f, 847.88f, 268f)
                quadTo(815.76f, 300f, 769.88f, 300f)
                quadTo(724f, 300f, 692f, 267.88f)
                close()
            }
        }.build()
        return _CheckCircleUnread!!
    }

@Suppress("ObjectPropertyName")
private var _CheckCircleUnread: ImageVector? = null

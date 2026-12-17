package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TurnSlightLeft: ImageVector
    get() {
        if (_TurnSlightLeft != null) {
            return _TurnSlightLeft!!
        }
        _TurnSlightLeft = ImageVector.Builder(
            name = "TurnSlightLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(548.5f, 791.37f)
                quadTo(540f, 782.75f, 540f, 770f)
                lineTo(540f, 502f)
                lineTo(300f, 262f)
                lineTo(300f, 359f)
                quadTo(300f, 371.75f, 291.32f, 380.37f)
                quadTo(282.65f, 389f, 269.82f, 389f)
                quadTo(257f, 389f, 248.5f, 380.37f)
                quadTo(240f, 371.75f, 240f, 359f)
                lineTo(240f, 190f)
                quadTo(240f, 177.25f, 248.63f, 168.62f)
                quadTo(257.25f, 160f, 270f, 160f)
                lineTo(439f, 160f)
                quadTo(451.75f, 160f, 460.38f, 168.68f)
                quadTo(469f, 177.35f, 469f, 190.18f)
                quadTo(469f, 203f, 460.38f, 211.5f)
                quadTo(451.75f, 220f, 439f, 220f)
                lineTo(342f, 220f)
                lineTo(582f, 460f)
                quadTo(590f, 468f, 595f, 478.96f)
                quadTo(600f, 489.91f, 600f, 502f)
                lineTo(600f, 770f)
                quadTo(600f, 782.75f, 591.32f, 791.37f)
                quadTo(582.65f, 800f, 569.82f, 800f)
                quadTo(557f, 800f, 548.5f, 791.37f)
                close()
            }
        }.build()
        return _TurnSlightLeft!!
    }

@Suppress("ObjectPropertyName")
private var _TurnSlightLeft: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Polyline: ImageVector
    get() {
        if (_Polyline != null) {
            return _Polyline!!
        }
        _Polyline = ImageVector.Builder(
            name = "Polyline",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 240f)
                lineTo(580f, 240f)
                lineTo(580f, 140f)
                lineTo(480f, 140f)
                lineTo(480f, 240f)
                close()
                moveTo(180f, 570f)
                lineTo(280f, 570f)
                lineTo(280f, 470f)
                lineTo(180f, 470f)
                lineTo(180f, 570f)
                close()
                moveTo(680f, 820f)
                lineTo(780f, 820f)
                lineTo(780f, 720f)
                lineTo(680f, 720f)
                lineTo(680f, 820f)
                close()
                moveTo(530f, 190f)
                close()
                moveTo(230f, 520f)
                close()
                moveTo(730f, 770f)
                close()
                moveTo(620f, 820f)
                lineTo(620f, 785f)
                lineTo(310f, 630f)
                lineTo(180f, 630f)
                quadTo(155.25f, 630f, 137.63f, 612.37f)
                quadTo(120f, 594.75f, 120f, 570f)
                lineTo(120f, 470f)
                quadTo(120f, 445.25f, 137.63f, 427.62f)
                quadTo(155.25f, 410f, 180f, 410f)
                lineTo(295f, 410f)
                lineTo(420f, 270.5f)
                lineTo(420f, 140f)
                quadTo(420f, 115.25f, 437.63f, 97.62f)
                quadTo(455.25f, 80f, 480f, 80f)
                lineTo(580f, 80f)
                quadTo(604.75f, 80f, 622.38f, 97.62f)
                quadTo(640f, 115.25f, 640f, 140f)
                lineTo(640f, 240f)
                quadTo(640f, 264.75f, 622.38f, 282.37f)
                quadTo(604.75f, 300f, 580f, 300f)
                lineTo(474f, 300f)
                lineTo(340f, 450f)
                lineTo(340f, 579f)
                lineTo(620f, 718f)
                quadTo(621f, 694f, 638.5f, 677f)
                quadTo(656f, 660f, 680f, 660f)
                lineTo(780f, 660f)
                quadTo(804.75f, 660f, 822.38f, 677.62f)
                quadTo(840f, 695.25f, 840f, 720f)
                lineTo(840f, 820f)
                quadTo(840f, 844.75f, 822.38f, 862.37f)
                quadTo(804.75f, 880f, 780f, 880f)
                lineTo(680f, 880f)
                quadTo(655.25f, 880f, 637.63f, 862.37f)
                quadTo(620f, 844.75f, 620f, 820f)
                close()
            }
        }.build()
        return _Polyline!!
    }

@Suppress("ObjectPropertyName")
private var _Polyline: ImageVector? = null

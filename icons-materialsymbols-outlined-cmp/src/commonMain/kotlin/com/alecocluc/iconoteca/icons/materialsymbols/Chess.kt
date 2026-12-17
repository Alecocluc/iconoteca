package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Chess: ImageVector
    get() {
        if (_Chess != null) {
            return _Chess!!
        }
        _Chess = ImageVector.Builder(
            name = "Chess",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 820f)
                lineTo(780f, 820f)
                lineTo(780f, 700f)
                lineTo(180f, 700f)
                lineTo(180f, 820f)
                close()
                moveTo(312f, 640f)
                lineTo(648f, 640f)
                lineTo(624f, 470f)
                lineTo(336f, 470f)
                lineTo(312f, 640f)
                close()
                moveTo(120f, 880f)
                lineTo(120f, 700f)
                quadTo(120f, 675.25f, 137.63f, 657.62f)
                quadTo(155.25f, 640f, 180f, 640f)
                lineTo(252f, 640f)
                lineTo(276f, 470f)
                lineTo(170f, 470f)
                lineTo(170f, 410f)
                lineTo(790f, 410f)
                lineTo(790f, 470f)
                lineTo(684f, 470f)
                lineTo(708f, 640f)
                lineTo(780f, 640f)
                quadTo(804.75f, 640f, 822.38f, 657.62f)
                quadTo(840f, 675.25f, 840f, 700f)
                lineTo(840f, 880f)
                lineTo(120f, 880f)
                close()
                moveTo(273f, 410f)
                lineTo(200f, 80f)
                quadTo(231f, 110f, 268f, 126.5f)
                quadTo(305f, 143f, 343.41f, 143f)
                quadTo(380f, 143f, 414.5f, 127f)
                quadTo(449f, 111f, 480f, 80f)
                quadTo(511f, 111f, 545.5f, 127f)
                quadTo(580f, 143f, 617f, 143f)
                quadTo(654f, 143f, 691.5f, 126.5f)
                quadTo(729f, 110f, 760f, 80f)
                lineTo(687f, 410f)
                lineTo(625f, 410f)
                lineTo(671f, 197f)
                quadTo(655f, 200f, 640.5f, 202f)
                quadTo(626f, 204f, 612f, 204f)
                quadTo(576f, 204f, 543f, 193.5f)
                quadTo(510f, 183f, 480f, 163f)
                quadTo(450f, 183f, 417f, 193.5f)
                quadTo(384f, 204f, 348f, 204f)
                quadTo(334f, 204f, 319.5f, 202f)
                quadTo(305f, 200f, 289f, 197f)
                lineTo(335f, 410f)
                lineTo(273f, 410f)
                close()
                moveTo(480f, 470f)
                close()
                moveTo(480f, 410f)
                close()
                moveTo(480f, 820f)
                close()
            }
        }.build()
        return _Chess!!
    }

@Suppress("ObjectPropertyName")
private var _Chess: ImageVector? = null

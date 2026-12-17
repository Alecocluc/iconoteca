package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.SystemUpdateAlt: ImageVector
    get() {
        if (_SystemUpdateAlt != null) {
            return _SystemUpdateAlt!!
        }
        _SystemUpdateAlt = ImageVector.Builder(
            name = "SystemUpdateAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(360f, 160f)
                quadTo(372.75f, 160f, 381.38f, 168.68f)
                quadTo(390f, 177.35f, 390f, 190.18f)
                quadTo(390f, 203f, 381.38f, 211.5f)
                quadTo(372.75f, 220f, 360f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(600f, 220f)
                quadTo(587.25f, 220f, 578.63f, 211.32f)
                quadTo(570f, 202.65f, 570f, 189.82f)
                quadTo(570f, 177f, 578.63f, 168.5f)
                quadTo(587.25f, 160f, 600f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(450f, 499f)
                lineTo(450f, 190f)
                quadTo(450f, 177.25f, 458.68f, 168.62f)
                quadTo(467.35f, 160f, 480.18f, 160f)
                quadTo(493f, 160f, 501.5f, 168.62f)
                quadTo(510f, 177.25f, 510f, 190f)
                lineTo(510f, 499f)
                lineTo(616f, 393f)
                quadTo(625f, 384f, 637f, 384.5f)
                quadTo(649f, 385f, 658f, 394f)
                quadTo(667f, 403f, 667f, 415.5f)
                quadTo(667f, 428f, 658f, 437f)
                lineTo(501f, 594f)
                quadTo(492f, 603f, 480f, 603f)
                quadTo(468f, 603f, 459f, 594f)
                lineTo(301f, 436f)
                quadTo(292f, 427f, 292.5f, 414.5f)
                quadTo(293f, 402f, 302f, 393f)
                quadTo(311f, 384f, 323.5f, 384f)
                quadTo(336f, 384f, 345f, 393f)
                lineTo(450f, 499f)
                close()
            }
        }.build()
        return _SystemUpdateAlt!!
    }

@Suppress("ObjectPropertyName")
private var _SystemUpdateAlt: ImageVector? = null

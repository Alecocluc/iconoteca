package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Attribution: ImageVector
    get() {
        if (_Attribution != null) {
            return _Attribution!!
        }
        _Attribution = ImageVector.Builder(
            name = "Attribution",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 343f)
                quadTo(429f, 343f, 403f, 354.5f)
                quadTo(377f, 366f, 377f, 390f)
                lineTo(377f, 558f)
                quadTo(377f, 564f, 381.5f, 568.5f)
                quadTo(386f, 573f, 392f, 573f)
                lineTo(436f, 573f)
                lineTo(436f, 709f)
                quadTo(436f, 727f, 449f, 740f)
                quadTo(462f, 753f, 480f, 753f)
                quadTo(498f, 753f, 511f, 740f)
                quadTo(524f, 727f, 524f, 709f)
                lineTo(524f, 573f)
                lineTo(568f, 573f)
                quadTo(574f, 573f, 578.5f, 568.5f)
                quadTo(583f, 564f, 583f, 558f)
                lineTo(583f, 390f)
                quadTo(583f, 366f, 557f, 354.5f)
                quadTo(531f, 343f, 480f, 343f)
                close()
                moveTo(323f, 849f)
                quadTo(250f, 818f, 196f, 764f)
                quadTo(142f, 710f, 111f, 637f)
                quadTo(80f, 564f, 80f, 480f)
                quadTo(80f, 396f, 111f, 323f)
                quadTo(142f, 250f, 196f, 196f)
                quadTo(250f, 142f, 323f, 111f)
                quadTo(396f, 80f, 480f, 80f)
                quadTo(564f, 80f, 637f, 111f)
                quadTo(710f, 142f, 764f, 196f)
                quadTo(818f, 250f, 849f, 323f)
                quadTo(880f, 396f, 880f, 480f)
                quadTo(880f, 564f, 849f, 637f)
                quadTo(818f, 710f, 764f, 764f)
                quadTo(710f, 818f, 637f, 849f)
                quadTo(564f, 880f, 480f, 880f)
                quadTo(396f, 880f, 323f, 849f)
                close()
                moveTo(722.5f, 722.5f)
                quadTo(820f, 625f, 820f, 480f)
                quadTo(820f, 335f, 722.5f, 237.5f)
                quadTo(625f, 140f, 480f, 140f)
                quadTo(335f, 140f, 237.5f, 237.5f)
                quadTo(140f, 335f, 140f, 480f)
                quadTo(140f, 625f, 237.5f, 722.5f)
                quadTo(335f, 820f, 480f, 820f)
                quadTo(625f, 820f, 722.5f, 722.5f)
                close()
                moveTo(518.5f, 298.5f)
                quadTo(534f, 283f, 534f, 260f)
                quadTo(534f, 237f, 518.5f, 221.5f)
                quadTo(503f, 206f, 480f, 206f)
                quadTo(457f, 206f, 441.5f, 221.5f)
                quadTo(426f, 237f, 426f, 260f)
                quadTo(426f, 283f, 441.5f, 298.5f)
                quadTo(457f, 314f, 480f, 314f)
                quadTo(503f, 314f, 518.5f, 298.5f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Attribution!!
    }

@Suppress("ObjectPropertyName")
private var _Attribution: ImageVector? = null

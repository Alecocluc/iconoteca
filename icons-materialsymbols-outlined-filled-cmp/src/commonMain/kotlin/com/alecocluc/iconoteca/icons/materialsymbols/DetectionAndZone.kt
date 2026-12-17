package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.DetectionAndZone: ImageVector
    get() {
        if (_DetectionAndZone != null) {
            return _DetectionAndZone!!
        }
        _DetectionAndZone = ImageVector.Builder(
            name = "DetectionAndZone",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 272f)
                lineTo(80f, 140f)
                quadTo(80f, 116f, 98f, 98f)
                quadTo(116f, 80f, 140f, 80f)
                lineTo(272f, 80f)
                lineTo(272f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 272f)
                lineTo(80f, 272f)
                close()
                moveTo(272f, 880f)
                lineTo(140f, 880f)
                quadTo(116f, 880f, 98f, 862f)
                quadTo(80f, 844f, 80f, 820f)
                lineTo(80f, 688f)
                lineTo(140f, 688f)
                lineTo(140f, 820f)
                lineTo(272f, 820f)
                lineTo(272f, 880f)
                close()
                moveTo(688f, 880f)
                lineTo(688f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 688f)
                lineTo(880f, 688f)
                lineTo(880f, 820f)
                quadTo(880f, 844f, 862f, 862f)
                quadTo(844f, 880f, 820f, 880f)
                lineTo(688f, 880f)
                close()
                moveTo(820f, 272f)
                lineTo(820f, 140f)
                lineTo(688f, 140f)
                lineTo(688f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 272f)
                lineTo(820f, 272f)
                close()
                moveTo(488.5f, 344.58f)
                quadTo(467f, 323.16f, 467f, 293.08f)
                quadTo(467f, 263f, 488.42f, 241.5f)
                quadTo(509.84f, 220f, 539.92f, 220f)
                quadTo(570f, 220f, 591.5f, 241.42f)
                quadTo(613f, 262.84f, 613f, 292.92f)
                quadTo(613f, 323f, 591.58f, 344.5f)
                quadTo(570.16f, 366f, 540.08f, 366f)
                quadTo(510f, 366f, 488.5f, 344.58f)
                close()
                moveTo(500f, 725f)
                lineTo(357f, 725f)
                lineTo(403f, 490f)
                lineTo(303f, 537f)
                lineTo(303f, 671f)
                lineTo(243f, 671f)
                lineTo(243f, 496f)
                lineTo(407f, 427f)
                quadTo(439f, 413f, 452.5f, 409.5f)
                quadTo(466f, 406f, 479.6f, 406f)
                quadTo(500f, 406f, 515.5f, 414.5f)
                quadTo(531f, 423f, 542f, 440f)
                lineTo(584f, 507f)
                quadTo(610f, 549f, 655f, 580f)
                quadTo(700f, 611f, 760f, 611f)
                lineTo(760f, 671f)
                quadTo(693f, 671f, 640.5f, 640f)
                quadTo(588f, 609f, 543f, 547f)
                lineTo(500f, 725f)
                close()
            }
        }.build()
        return _DetectionAndZone!!
    }

@Suppress("ObjectPropertyName")
private var _DetectionAndZone: ImageVector? = null

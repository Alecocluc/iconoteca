package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Euro: ImageVector
    get() {
        if (_Euro != null) {
            return _Euro!!
        }
        _Euro = ImageVector.Builder(
            name = "Euro",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(600f, 840f)
                quadTo(485f, 840f, 387.5f, 772.5f)
                quadTo(290f, 705f, 255f, 590f)
                lineTo(150f, 590f)
                quadTo(137f, 590f, 128.5f, 581.5f)
                quadTo(120f, 573f, 120f, 560f)
                quadTo(120f, 547f, 128.5f, 538.5f)
                quadTo(137f, 530f, 150f, 530f)
                lineTo(243f, 530f)
                quadTo(239f, 502f, 239.5f, 480f)
                quadTo(240f, 458f, 243f, 430f)
                lineTo(150f, 430f)
                quadTo(137f, 430f, 128.5f, 421.5f)
                quadTo(120f, 413f, 120f, 400f)
                quadTo(120f, 387f, 128.5f, 378.5f)
                quadTo(137f, 370f, 150f, 370f)
                lineTo(255f, 370f)
                quadTo(290f, 255f, 387.5f, 187.5f)
                quadTo(485f, 120f, 600f, 120f)
                quadTo(660f, 120f, 714.5f, 138.5f)
                quadTo(769f, 157f, 816f, 192f)
                quadTo(826f, 200f, 827f, 212f)
                quadTo(828f, 224f, 819f, 233f)
                quadTo(810f, 242f, 797f, 242.5f)
                quadTo(784f, 243f, 773f, 235f)
                quadTo(735f, 208f, 691f, 194f)
                quadTo(647f, 180f, 600f, 180f)
                quadTo(506f, 180f, 428.5f, 232.5f)
                quadTo(351f, 285f, 319f, 370f)
                lineTo(570f, 370f)
                quadTo(583f, 370f, 591.5f, 378.5f)
                quadTo(600f, 387f, 600f, 400f)
                quadTo(600f, 413f, 591.5f, 421.5f)
                quadTo(583f, 430f, 570f, 430f)
                lineTo(304f, 430f)
                quadTo(299f, 457f, 299f, 480f)
                quadTo(299f, 503f, 304f, 530f)
                lineTo(570f, 530f)
                quadTo(583f, 530f, 591.5f, 538.5f)
                quadTo(600f, 547f, 600f, 560f)
                quadTo(600f, 573f, 591.5f, 581.5f)
                quadTo(583f, 590f, 570f, 590f)
                lineTo(319f, 590f)
                quadTo(351f, 675f, 428.5f, 727.5f)
                quadTo(506f, 780f, 600f, 780f)
                quadTo(645f, 780f, 689.5f, 766.5f)
                quadTo(734f, 753f, 773f, 725f)
                quadTo(784f, 717f, 797f, 717.5f)
                quadTo(810f, 718f, 819f, 727f)
                quadTo(828f, 736f, 827f, 748f)
                quadTo(826f, 760f, 816f, 768f)
                quadTo(773f, 800f, 717f, 820f)
                quadTo(661f, 840f, 600f, 840f)
                close()
            }
        }.build()
        return _Euro!!
    }

@Suppress("ObjectPropertyName")
private var _Euro: ImageVector? = null

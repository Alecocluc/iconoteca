package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Camera: ImageVector
    get() {
        if (_Camera != null) {
            return _Camera!!
        }
        _Camera = ImageVector.Builder(
            name = "Camera",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(454f, 358f)
                lineTo(799f, 358f)
                quadTo(771f, 284f, 710f, 227.5f)
                quadTo(649f, 171f, 571f, 150f)
                lineTo(454f, 358f)
                close()
                moveTo(361f, 441f)
                lineTo(535f, 142f)
                quadTo(523f, 141f, 508f, 140.5f)
                quadTo(493f, 140f, 480f, 140f)
                quadTo(408f, 140f, 348f, 166f)
                quadTo(288f, 192f, 240f, 238f)
                lineTo(361f, 441f)
                close()
                moveTo(150f, 567f)
                lineTo(387f, 567f)
                lineTo(217f, 264f)
                quadTo(179f, 309f, 159.5f, 364.5f)
                quadTo(140f, 420f, 140f, 480f)
                quadTo(140f, 501f, 142f, 524f)
                quadTo(144f, 547f, 150f, 567f)
                close()
                moveTo(390f, 809f)
                lineTo(510f, 602f)
                lineTo(162f, 602f)
                quadTo(190f, 676f, 250.5f, 732.5f)
                quadTo(311f, 789f, 390f, 809f)
                close()
                moveTo(480f, 820f)
                quadTo(552f, 820f, 612.5f, 794f)
                quadTo(673f, 768f, 720f, 722f)
                lineTo(600f, 519f)
                lineTo(425f, 818f)
                quadTo(438f, 819f, 452.5f, 819.5f)
                quadTo(467f, 820f, 480f, 820f)
                close()
                moveTo(744f, 696f)
                quadTo(778f, 654f, 799f, 597f)
                quadTo(820f, 540f, 820f, 480f)
                quadTo(820f, 458f, 818f, 435.5f)
                quadTo(816f, 413f, 811f, 392f)
                lineTo(574f, 392f)
                lineTo(744f, 696f)
                close()
                moveTo(480f, 480f)
                close()
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324.5f)
                quadTo(143f, 252f, 197.5f, 197.5f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 635.5f, 111.5f)
                quadTo(708f, 143f, 762.5f, 197.5f)
                quadTo(817f, 252f, 848.5f, 324.5f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 762.5f, 762.5f)
                quadTo(708f, 817f, 635.5f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
            }
        }.build()
        return _Camera!!
    }

@Suppress("ObjectPropertyName")
private var _Camera: ImageVector? = null

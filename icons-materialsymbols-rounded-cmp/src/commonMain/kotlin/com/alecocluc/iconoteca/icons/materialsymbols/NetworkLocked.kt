package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.NetworkLocked: ImageVector
    get() {
        if (_NetworkLocked != null) {
            return _NetworkLocked!!
        }
        _NetworkLocked = ImageVector.Builder(
            name = "NetworkLocked",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(131f, 829f)
                lineTo(829f, 131f)
                quadTo(843f, 117f, 861.5f, 124.66f)
                quadTo(880f, 132.31f, 880f, 152f)
                lineTo(880f, 458f)
                quadTo(880f, 470.75f, 871.32f, 479.37f)
                quadTo(862.65f, 488f, 849.82f, 488f)
                quadTo(837f, 488f, 828.5f, 479.37f)
                quadTo(820f, 470.75f, 820f, 458f)
                lineTo(820f, 224f)
                lineTo(224f, 820f)
                lineTo(583f, 820f)
                quadTo(595.75f, 820f, 604.38f, 828.68f)
                quadTo(613f, 837.35f, 613f, 850.18f)
                quadTo(613f, 863f, 604.38f, 871.5f)
                quadTo(595.75f, 880f, 583f, 880f)
                lineTo(152f, 880f)
                quadTo(132.31f, 880f, 124.66f, 861.5f)
                quadTo(117f, 843f, 131f, 829f)
                close()
                moveTo(715f, 880f)
                quadTo(700f, 880f, 686.5f, 866.5f)
                quadTo(673f, 853f, 673f, 838f)
                lineTo(673f, 716f)
                quadTo(673f, 701f, 686.5f, 687.5f)
                quadTo(700f, 674f, 715f, 674f)
                lineTo(715f, 634f)
                quadTo(715f, 598f, 738.5f, 573f)
                quadTo(762f, 548f, 797f, 548f)
                quadTo(832f, 548f, 855f, 573f)
                quadTo(878f, 598f, 878f, 634f)
                lineTo(878f, 674f)
                lineTo(879f, 674f)
                quadTo(893f, 674f, 906.5f, 687.5f)
                quadTo(920f, 701f, 920f, 716f)
                lineTo(920f, 838f)
                quadTo(920f, 853f, 906.5f, 866.5f)
                quadTo(893f, 880f, 879f, 880f)
                lineTo(715f, 880f)
                close()
                moveTo(755f, 674f)
                lineTo(839f, 674f)
                lineTo(839f, 634f)
                quadTo(839f, 614.45f, 827.5f, 601.23f)
                quadTo(816f, 588f, 796.5f, 588f)
                quadTo(777f, 588f, 766f, 601.23f)
                quadTo(755f, 614.45f, 755f, 634f)
                lineTo(755f, 674f)
                close()
                moveTo(224f, 820f)
                lineTo(820f, 224f)
                quadTo(685.42f, 358.84f, 522f, 522f)
                quadTo(358.58f, 685.16f, 224f, 820f)
                close()
            }
        }.build()
        return _NetworkLocked!!
    }

@Suppress("ObjectPropertyName")
private var _NetworkLocked: ImageVector? = null

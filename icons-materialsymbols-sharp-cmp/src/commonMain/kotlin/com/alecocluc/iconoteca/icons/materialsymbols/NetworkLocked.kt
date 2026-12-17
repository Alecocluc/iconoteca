package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.NetworkLocked: ImageVector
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
                moveTo(80f, 880f)
                lineTo(880f, 80f)
                lineTo(880f, 488f)
                lineTo(820f, 488f)
                lineTo(820f, 224f)
                lineTo(224f, 820f)
                lineTo(613f, 820f)
                lineTo(613f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(673f, 880f)
                lineTo(673f, 674f)
                lineTo(715f, 674f)
                lineTo(715f, 634f)
                quadTo(715f, 598f, 738.5f, 573f)
                quadTo(762f, 548f, 797f, 548f)
                quadTo(832f, 548f, 855f, 573f)
                quadTo(878f, 598f, 878f, 634f)
                lineTo(878f, 674f)
                lineTo(920f, 674f)
                lineTo(920f, 880f)
                lineTo(673f, 880f)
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

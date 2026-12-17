package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Unknown5: ImageVector
    get() {
        if (_Unknown5 != null) {
            return _Unknown5!!
        }
        _Unknown5 = ImageVector.Builder(
            name = "Unknown5",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 472f)
                lineTo(160f, 412f)
                lineTo(474f, 412f)
                lineTo(474f, 472f)
                lineTo(160f, 472f)
                close()
                moveTo(480f, 880f)
                quadTo(400f, 880f, 324.5f, 850.5f)
                quadTo(249f, 821f, 195f, 764f)
                lineTo(236f, 723f)
                quadTo(288f, 771f, 348f, 795.5f)
                quadTo(408f, 820f, 480f, 820f)
                quadTo(629f, 820f, 724.5f, 724.5f)
                quadTo(820f, 629f, 820f, 480f)
                quadTo(820f, 331f, 724.5f, 235.5f)
                quadTo(629f, 140f, 480f, 140f)
                lineTo(480f, 80f)
                quadTo(565f, 80f, 638f, 110.5f)
                quadTo(711f, 141f, 765f, 195f)
                quadTo(819f, 249f, 849.5f, 322f)
                quadTo(880f, 395f, 880f, 480f)
                quadTo(880f, 565f, 849.5f, 638f)
                quadTo(819f, 711f, 765f, 765f)
                quadTo(711f, 819f, 638f, 849.5f)
                quadTo(565f, 880f, 480f, 880f)
                close()
            }
        }.build()
        return _Unknown5!!
    }

@Suppress("ObjectPropertyName")
private var _Unknown5: ImageVector? = null

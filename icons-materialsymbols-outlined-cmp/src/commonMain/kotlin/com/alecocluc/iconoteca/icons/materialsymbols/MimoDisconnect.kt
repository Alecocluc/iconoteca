package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MimoDisconnect: ImageVector
    get() {
        if (_MimoDisconnect != null) {
            return _MimoDisconnect!!
        }
        _MimoDisconnect = ImageVector.Builder(
            name = "MimoDisconnect",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(138f, 120f)
                lineTo(197f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 660f)
                lineTo(595f, 660f)
                lineTo(28f, 94f)
                lineTo(71f, 52f)
                lineTo(852f, 840f)
                lineTo(820f, 883f)
                lineTo(652f, 720f)
                lineTo(700f, 766f)
                lineTo(700f, 840f)
                lineTo(260f, 840f)
                lineTo(260f, 767f)
                lineTo(307f, 720f)
                lineTo(140f, 720f)
                quadTo(116f, 720f, 98f, 702f)
                quadTo(80f, 684f, 80f, 660f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 97.5f, 138f)
                quadTo(115f, 120f, 138f, 120f)
                close()
                moveTo(820f, 120f)
                quadTo(843f, 120f, 861.5f, 138.5f)
                quadTo(880f, 157f, 880f, 180f)
                lineTo(880f, 660f)
                quadTo(880f, 682.85f, 861f, 700.42f)
                quadTo(842f, 718f, 820f, 720f)
                lineTo(820f, 180f)
                lineTo(285f, 180f)
                lineTo(225f, 120f)
                lineTo(820f, 120f)
                close()
                moveTo(553f, 447f)
                close()
                moveTo(367f, 433f)
                close()
            }
        }.build()
        return _MimoDisconnect!!
    }

@Suppress("ObjectPropertyName")
private var _MimoDisconnect: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.RamenDining: ImageVector
    get() {
        if (_RamenDining != null) {
            return _RamenDining!!
        }
        _RamenDining = ImageVector.Builder(
            name = "RamenDining",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(376f, 820f)
                lineTo(583f, 820f)
                lineTo(583f, 764f)
                lineTo(619f, 749f)
                quadTo(693f, 718f, 740.5f, 668.5f)
                quadTo(788f, 619f, 808f, 560f)
                lineTo(152f, 560f)
                quadTo(172f, 619f, 220f, 669f)
                quadTo(268f, 719f, 340f, 749f)
                lineTo(376f, 764f)
                lineTo(376f, 820f)
                close()
                moveTo(316f, 880f)
                lineTo(316f, 802f)
                quadTo(211f, 760f, 149f, 680f)
                quadTo(87f, 600f, 80f, 500f)
                lineTo(160f, 500f)
                lineTo(160f, 160f)
                lineTo(880f, 80f)
                lineTo(880f, 130f)
                lineTo(410f, 182f)
                lineTo(410f, 269f)
                lineTo(880f, 269f)
                lineTo(880f, 319f)
                lineTo(410f, 319f)
                lineTo(410f, 500f)
                lineTo(880f, 500f)
                quadTo(874f, 600f, 810.5f, 680f)
                quadTo(747f, 760f, 643f, 802f)
                lineTo(643f, 880f)
                lineTo(316f, 880f)
                close()
                moveTo(310f, 269f)
                lineTo(360f, 269f)
                lineTo(360f, 187f)
                lineTo(310f, 193f)
                lineTo(310f, 269f)
                close()
                moveTo(210f, 269f)
                lineTo(260f, 269f)
                lineTo(260f, 198f)
                lineTo(210f, 204f)
                lineTo(210f, 269f)
                close()
                moveTo(310f, 500f)
                lineTo(360f, 500f)
                lineTo(360f, 319f)
                lineTo(310f, 319f)
                lineTo(310f, 500f)
                close()
                moveTo(210f, 500f)
                lineTo(260f, 500f)
                lineTo(260f, 319f)
                lineTo(210f, 319f)
                lineTo(210f, 500f)
                close()
                moveTo(480f, 560f)
                close()
            }
        }.build()
        return _RamenDining!!
    }

@Suppress("ObjectPropertyName")
private var _RamenDining: ImageVector? = null

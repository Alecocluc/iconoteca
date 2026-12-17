package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.IframeOff: ImageVector
    get() {
        if (_IframeOff != null) {
            return _IframeOff!!
        }
        _IframeOff = ImageVector.Builder(
            name = "IframeOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(833f, 919f)
                lineTo(714f, 800f)
                lineTo(140f, 800f)
                quadTo(115f, 800f, 97.5f, 782.5f)
                quadTo(80f, 765f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 195f, 97.5f, 177.5f)
                quadTo(115f, 160f, 140f, 160f)
                lineTo(160f, 160f)
                lineTo(160f, 246f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                close()
                moveTo(140f, 740f)
                lineTo(654f, 740f)
                lineTo(218f, 304f)
                lineTo(140f, 304f)
                lineTo(140f, 740f)
                close()
                moveTo(865f, 779f)
                lineTo(820f, 734f)
                lineTo(820f, 304f)
                lineTo(390f, 304f)
                lineTo(246f, 160f)
                lineTo(820f, 160f)
                quadTo(845f, 160f, 862.5f, 177.5f)
                quadTo(880f, 195f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 751f, 876f, 761f)
                quadTo(872f, 771f, 865f, 779f)
                close()
                moveTo(720f, 634f)
                lineTo(660f, 574f)
                lineTo(660f, 460f)
                lineTo(546f, 460f)
                lineTo(486f, 400f)
                lineTo(720f, 400f)
                lineTo(720f, 634f)
                close()
            }
        }.build()
        return _IframeOff!!
    }

@Suppress("ObjectPropertyName")
private var _IframeOff: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Backspace: ImageVector
    get() {
        if (_Backspace != null) {
            return _Backspace!!
        }
        _Backspace = ImageVector.Builder(
            name = "Backspace",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 634f)
                lineTo(560f, 522f)
                lineTo(672f, 634f)
                lineTo(715f, 591f)
                lineTo(602f, 480f)
                lineTo(713f, 369f)
                lineTo(670f, 326f)
                lineTo(560f, 438f)
                lineTo(448f, 326f)
                lineTo(405f, 369f)
                lineTo(518f, 480f)
                lineTo(405f, 591f)
                lineTo(448f, 634f)
                close()
                moveTo(350f, 800f)
                quadTo(335.75f, 800f, 323f, 793.62f)
                quadTo(310.25f, 787.25f, 302f, 776f)
                lineTo(80f, 480f)
                lineTo(301f, 184f)
                quadTo(309.25f, 172.75f, 322f, 166.37f)
                quadTo(334.75f, 160f, 349f, 160f)
                lineTo(821f, 160f)
                quadTo(845.75f, 160f, 863.38f, 177.62f)
                quadTo(881f, 195.25f, 881f, 220f)
                lineTo(881f, 740f)
                quadTo(881f, 764.75f, 863.38f, 782.37f)
                quadTo(845.75f, 800f, 821f, 800f)
                lineTo(350f, 800f)
                close()
                moveTo(155f, 480f)
                lineTo(350f, 740f)
                lineTo(821f, 740f)
                lineTo(821f, 220f)
                lineTo(350f, 220f)
                lineTo(155f, 480f)
                close()
                moveTo(586f, 480f)
                close()
            }
        }.build()
        return _Backspace!!
    }

@Suppress("ObjectPropertyName")
private var _Backspace: ImageVector? = null

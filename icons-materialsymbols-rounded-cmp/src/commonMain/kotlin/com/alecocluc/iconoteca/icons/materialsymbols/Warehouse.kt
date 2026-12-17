package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Warehouse: ImageVector
    get() {
        if (_Warehouse != null) {
            return _Warehouse!!
        }
        _Warehouse = ImageVector.Builder(
            name = "Warehouse",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 184f)
                lineTo(140f, 320f)
                lineTo(140f, 780f)
                lineTo(260f, 780f)
                lineTo(260f, 520f)
                quadTo(260f, 495.25f, 277.63f, 477.62f)
                quadTo(295.25f, 460f, 320f, 460f)
                lineTo(640f, 460f)
                quadTo(664.75f, 460f, 682.38f, 477.62f)
                quadTo(700f, 495.25f, 700f, 520f)
                lineTo(700f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 320f)
                lineTo(480f, 184f)
                close()
                moveTo(80f, 780f)
                lineTo(80f, 321f)
                quadTo(80f, 302.15f, 90.5f, 287.08f)
                quadTo(101f, 272f, 118f, 265f)
                lineTo(458f, 129f)
                quadTo(469f, 124f, 480f, 124f)
                quadTo(491f, 124f, 502f, 129f)
                lineTo(842f, 265f)
                quadTo(859f, 272f, 869.5f, 287.08f)
                quadTo(880f, 302.15f, 880f, 321f)
                lineTo(880f, 780f)
                quadTo(880f, 804.75f, 862.38f, 822.37f)
                quadTo(844.75f, 840f, 820f, 840f)
                lineTo(640f, 840f)
                lineTo(640f, 520f)
                lineTo(320f, 520f)
                lineTo(320f, 840f)
                lineTo(140f, 840f)
                quadTo(115.25f, 840f, 97.63f, 822.37f)
                quadTo(80f, 804.75f, 80f, 780f)
                close()
                moveTo(370f, 840f)
                lineTo(370f, 780f)
                lineTo(430f, 780f)
                lineTo(430f, 840f)
                lineTo(370f, 840f)
                close()
                moveTo(450f, 720f)
                lineTo(450f, 660f)
                lineTo(510f, 660f)
                lineTo(510f, 720f)
                lineTo(450f, 720f)
                close()
                moveTo(530f, 840f)
                lineTo(530f, 780f)
                lineTo(590f, 780f)
                lineTo(590f, 840f)
                lineTo(530f, 840f)
                close()
                moveTo(320f, 460f)
                lineTo(640f, 460f)
                lineTo(320f, 460f)
                close()
            }
        }.build()
        return _Warehouse!!
    }

@Suppress("ObjectPropertyName")
private var _Warehouse: ImageVector? = null

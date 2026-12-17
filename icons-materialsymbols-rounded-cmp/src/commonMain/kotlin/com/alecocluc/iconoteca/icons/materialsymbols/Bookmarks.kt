package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Bookmarks: ImageVector
    get() {
        if (_Bookmarks != null) {
            return _Bookmarks!!
        }
        _Bookmarks = ImageVector.Builder(
            name = "Bookmarks",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(400f, 761f)
                lineTo(203f, 859f)
                quadTo(188f, 867f, 174f, 858.25f)
                quadTo(160f, 849.5f, 160f, 832f)
                lineTo(160f, 299f)
                quadTo(160f, 274.25f, 177.63f, 256.62f)
                quadTo(195.25f, 239f, 220f, 239f)
                lineTo(580f, 239f)
                quadTo(604.75f, 239f, 622.38f, 256.62f)
                quadTo(640f, 274.25f, 640f, 299f)
                lineTo(640f, 832f)
                quadTo(640f, 849.5f, 626f, 858.25f)
                quadTo(612f, 867f, 597f, 859f)
                lineTo(400f, 761f)
                close()
                moveTo(220f, 783f)
                lineTo(373f, 707f)
                quadTo(385.72f, 701f, 399.86f, 701f)
                quadTo(414f, 701f, 427f, 707f)
                lineTo(580f, 783f)
                lineTo(580f, 299f)
                lineTo(220f, 299f)
                lineTo(220f, 783f)
                close()
                moveTo(748.5f, 712.37f)
                quadTo(740f, 703.75f, 740f, 691f)
                lineTo(740f, 139f)
                lineTo(314f, 139f)
                quadTo(301.25f, 139f, 292.63f, 130.32f)
                quadTo(284f, 121.65f, 284f, 108.82f)
                quadTo(284f, 96f, 292.63f, 87.5f)
                quadTo(301.25f, 79f, 314f, 79f)
                lineTo(740f, 79f)
                quadTo(764.75f, 79f, 782.38f, 96.62f)
                quadTo(800f, 114.25f, 800f, 139f)
                lineTo(800f, 691f)
                quadTo(800f, 703.75f, 791.32f, 712.37f)
                quadTo(782.65f, 721f, 769.82f, 721f)
                quadTo(757f, 721f, 748.5f, 712.37f)
                close()
                moveTo(220f, 299f)
                lineTo(580f, 299f)
                lineTo(220f, 299f)
                close()
            }
        }.build()
        return _Bookmarks!!
    }

@Suppress("ObjectPropertyName")
private var _Bookmarks: ImageVector? = null

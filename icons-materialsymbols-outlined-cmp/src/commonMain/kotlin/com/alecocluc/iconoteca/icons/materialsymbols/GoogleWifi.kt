package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.GoogleWifi: ImageVector
    get() {
        if (_GoogleWifi != null) {
            return _GoogleWifi!!
        }
        _GoogleWifi = ImageVector.Builder(
            name = "GoogleWifi",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164f, 420f)
                lineTo(796f, 420f)
                lineTo(784.26f, 220f)
                lineTo(176f, 220f)
                lineTo(164f, 420f)
                close()
                moveTo(145f, 710f)
                lineTo(815f, 710f)
                lineTo(800f, 480f)
                lineTo(160f, 480f)
                lineTo(145f, 710f)
                close()
                moveTo(198f, 800f)
                lineTo(187f, 770f)
                lineTo(144f, 770f)
                quadTo(118.19f, 770f, 100.59f, 751.18f)
                quadTo(83f, 732.35f, 85f, 706f)
                lineTo(116f, 216f)
                quadTo(118f, 192f, 135.1f, 176f)
                quadTo(152.21f, 160f, 176f, 160f)
                lineTo(784f, 160f)
                quadTo(807.79f, 160f, 824.9f, 176f)
                quadTo(842f, 192f, 844f, 216f)
                lineTo(875f, 706f)
                quadTo(877f, 732.35f, 859.41f, 751.18f)
                quadTo(841.81f, 770f, 816f, 770f)
                lineTo(773f, 770f)
                lineTo(762f, 800f)
                lineTo(198f, 800f)
                close()
            }
        }.build()
        return _GoogleWifi!!
    }

@Suppress("ObjectPropertyName")
private var _GoogleWifi: ImageVector? = null

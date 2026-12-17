package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.GoogleWifi: ImageVector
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
                moveTo(104f, 410f)
                lineTo(116f, 216f)
                quadTo(118f, 192f, 135f, 176f)
                quadTo(152f, 160f, 176f, 160f)
                lineTo(784f, 160f)
                quadTo(808f, 160f, 825f, 176f)
                quadTo(842f, 192f, 844f, 216f)
                lineTo(857f, 410f)
                lineTo(104f, 410f)
                close()
                moveTo(198f, 800f)
                lineTo(187f, 770f)
                lineTo(144f, 770f)
                quadTo(118f, 770f, 100.5f, 751f)
                quadTo(83f, 732f, 85f, 706f)
                lineTo(100f, 470f)
                lineTo(860f, 470f)
                lineTo(875f, 706f)
                quadTo(877f, 732f, 859.5f, 751f)
                quadTo(842f, 770f, 816f, 770f)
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

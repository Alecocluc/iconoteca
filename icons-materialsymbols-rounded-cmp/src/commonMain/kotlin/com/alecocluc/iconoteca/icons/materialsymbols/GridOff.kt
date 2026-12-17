package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.GridOff: ImageVector
    get() {
        if (_GridOff != null) {
            return _GridOff!!
        }
        _GridOff = ImageVector.Builder(
            name = "GridOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(340f, 780f)
                lineTo(340f, 620f)
                lineTo(180f, 620f)
                lineTo(180f, 780f)
                lineTo(340f, 780f)
                close()
                moveTo(560f, 780f)
                lineTo(560f, 646f)
                lineTo(534f, 620f)
                lineTo(400f, 620f)
                lineTo(400f, 780f)
                lineTo(560f, 780f)
                close()
                moveTo(620f, 780f)
                close()
                moveTo(706f, 620f)
                close()
                moveTo(340f, 560f)
                lineTo(340f, 426f)
                lineTo(314f, 400f)
                lineTo(180f, 400f)
                lineTo(180f, 560f)
                lineTo(340f, 560f)
                close()
                moveTo(400f, 560f)
                close()
                moveTo(780f, 560f)
                lineTo(780f, 400f)
                lineTo(620f, 400f)
                lineTo(620f, 534f)
                lineTo(646f, 560f)
                lineTo(780f, 560f)
                close()
                moveTo(486f, 400f)
                close()
                moveTo(180f, 340f)
                close()
                moveTo(560f, 340f)
                lineTo(560f, 180f)
                lineTo(400f, 180f)
                lineTo(400f, 314f)
                lineTo(426f, 340f)
                lineTo(560f, 340f)
                close()
                moveTo(780f, 340f)
                lineTo(780f, 180f)
                lineTo(620f, 180f)
                lineTo(620f, 340f)
                lineTo(780f, 340f)
                close()
                moveTo(266f, 180f)
                close()
                moveTo(840f, 754f)
                lineTo(206f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 754f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 120f)
                lineTo(840f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(812f, 897f)
                lineTo(47f, 133f)
                quadTo(38f, 124f, 38.5f, 111.5f)
                quadTo(39f, 99f, 48f, 90f)
                quadTo(57f, 81f, 69.5f, 81f)
                quadTo(82f, 81f, 91f, 90f)
                lineTo(855f, 855f)
                quadTo(864f, 864f, 864f, 876f)
                quadTo(864f, 888f, 855f, 897.39f)
                quadTo(846f, 906f, 833.5f, 906f)
                quadTo(821f, 906f, 812f, 897f)
                close()
            }
        }.build()
        return _GridOff!!
    }

@Suppress("ObjectPropertyName")
private var _GridOff: ImageVector? = null

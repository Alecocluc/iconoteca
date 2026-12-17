package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.QueueMusic: ImageVector
    get() {
        if (_QueueMusic != null) {
            return _QueueMusic!!
        }
        _QueueMusic = ImageVector.Builder(
            name = "QueueMusic",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(642.94f, 800f)
                quadTo(595f, 800f, 561.5f, 766.44f)
                quadTo(528f, 732.88f, 528f, 684.94f)
                quadTo(528f, 637f, 560.67f, 603.5f)
                quadTo(593.33f, 570f, 640f, 570f)
                quadTo(655.97f, 570f, 670.48f, 573f)
                quadTo(685f, 576f, 698f, 583f)
                lineTo(698f, 240f)
                lineTo(880f, 240f)
                lineTo(880f, 311f)
                lineTo(758f, 311f)
                lineTo(758f, 686f)
                quadTo(758f, 733.5f, 724.44f, 766.75f)
                quadTo(690.88f, 800f, 642.94f, 800f)
                close()
                moveTo(120f, 640f)
                lineTo(120f, 580f)
                lineTo(426f, 580f)
                lineTo(426f, 640f)
                lineTo(120f, 640f)
                close()
                moveTo(120f, 470f)
                lineTo(120f, 410f)
                lineTo(593f, 410f)
                lineTo(593f, 470f)
                lineTo(120f, 470f)
                close()
                moveTo(120f, 300f)
                lineTo(120f, 240f)
                lineTo(593f, 240f)
                lineTo(593f, 300f)
                lineTo(120f, 300f)
                close()
            }
        }.build()
        return _QueueMusic!!
    }

@Suppress("ObjectPropertyName")
private var _QueueMusic: ImageVector? = null

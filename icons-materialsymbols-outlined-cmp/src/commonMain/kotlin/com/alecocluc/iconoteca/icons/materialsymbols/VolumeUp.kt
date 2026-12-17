package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.VolumeUp: ImageVector
    get() {
        if (_VolumeUp != null) {
            return _VolumeUp!!
        }
        _VolumeUp = ImageVector.Builder(
            name = "VolumeUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(560f, 829f)
                lineTo(560f, 767f)
                quadTo(657f, 739f, 718.5f, 659.5f)
                quadTo(780f, 580f, 780f, 479f)
                quadTo(780f, 378f, 719f, 298f)
                quadTo(658f, 218f, 560f, 191f)
                lineTo(560f, 129f)
                quadTo(684f, 157f, 762f, 254.5f)
                quadTo(840f, 352f, 840f, 479f)
                quadTo(840f, 606f, 762f, 703.5f)
                quadTo(684f, 801f, 560f, 829f)
                close()
                moveTo(120f, 600f)
                lineTo(120f, 360f)
                lineTo(280f, 360f)
                lineTo(480f, 160f)
                lineTo(480f, 800f)
                lineTo(280f, 600f)
                lineTo(120f, 600f)
                close()
                moveTo(540f, 648f)
                lineTo(540f, 311f)
                quadTo(595f, 328f, 627.5f, 375f)
                quadTo(660f, 422f, 660f, 480f)
                quadTo(660f, 537f, 627f, 584f)
                quadTo(594f, 631f, 540f, 648f)
                close()
                moveTo(420f, 312f)
                lineTo(307f, 420f)
                lineTo(180f, 420f)
                lineTo(180f, 540f)
                lineTo(307f, 540f)
                lineTo(420f, 649f)
                lineTo(420f, 312f)
                close()
                moveTo(326f, 480f)
                close()
            }
        }.build()
        return _VolumeUp!!
    }

@Suppress("ObjectPropertyName")
private var _VolumeUp: ImageVector? = null

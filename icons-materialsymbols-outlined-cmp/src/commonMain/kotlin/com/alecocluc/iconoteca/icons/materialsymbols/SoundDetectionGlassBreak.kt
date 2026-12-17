package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SoundDetectionGlassBreak: ImageVector
    get() {
        if (_SoundDetectionGlassBreak != null) {
            return _SoundDetectionGlassBreak!!
        }
        _SoundDetectionGlassBreak = ImageVector.Builder(
            name = "SoundDetectionGlassBreak",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 598f)
                lineTo(379f, 398f)
                lineTo(538f, 557f)
                lineTo(780f, 286f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 376f)
                lineTo(541f, 644f)
                lineTo(380f, 483f)
                lineTo(180f, 684f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _SoundDetectionGlassBreak!!
    }

@Suppress("ObjectPropertyName")
private var _SoundDetectionGlassBreak: ImageVector? = null

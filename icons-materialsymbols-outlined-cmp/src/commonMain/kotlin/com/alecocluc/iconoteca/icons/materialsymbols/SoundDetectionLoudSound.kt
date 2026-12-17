package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SoundDetectionLoudSound: ImageVector
    get() {
        if (_SoundDetectionLoudSound != null) {
            return _SoundDetectionLoudSound!!
        }
        _SoundDetectionLoudSound = ImageVector.Builder(
            name = "SoundDetectionLoudSound",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(708f, 704f)
                lineTo(483f, 704f)
                lineTo(355f, 832f)
                quadTo(338f, 849f, 312.5f, 849f)
                quadTo(287f, 849f, 270f, 832f)
                lineTo(129f, 690f)
                quadTo(112f, 673f, 112f, 648f)
                quadTo(112f, 623f, 129f, 606f)
                lineTo(256f, 478f)
                lineTo(256f, 253f)
                lineTo(708f, 704f)
                close()
                moveTo(561f, 644f)
                lineTo(316f, 401f)
                lineTo(316f, 503f)
                lineTo(171f, 648f)
                lineTo(312f, 789f)
                lineTo(457f, 644f)
                lineTo(561f, 644f)
                close()
                moveTo(289f, 175f)
                quadTo(396f, 107f, 520.5f, 120.5f)
                quadTo(645f, 134f, 735f, 224f)
                quadTo(825f, 314f, 838.5f, 438.5f)
                quadTo(852f, 563f, 784f, 670f)
                lineTo(740f, 626f)
                quadTo(789f, 537f, 776.5f, 438f)
                quadTo(764f, 339f, 692f, 267f)
                quadTo(620f, 195f, 520.5f, 182f)
                quadTo(421f, 169f, 333f, 219f)
                lineTo(289f, 175f)
                close()
                moveTo(424f, 310f)
                quadTo(472f, 293f, 522f, 304.5f)
                quadTo(572f, 316f, 608f, 352f)
                quadTo(644f, 388f, 655f, 438f)
                quadTo(666f, 488f, 649f, 536f)
                lineTo(599f, 485f)
                quadTo(601f, 460f, 592.5f, 436.5f)
                quadTo(584f, 413f, 566f, 395f)
                quadTo(548f, 377f, 524.5f, 368f)
                quadTo(501f, 359f, 475f, 361f)
                lineTo(424f, 310f)
                close()
                moveTo(366f, 595f)
                close()
            }
        }.build()
        return _SoundDetectionLoudSound!!
    }

@Suppress("ObjectPropertyName")
private var _SoundDetectionLoudSound: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SettingsVideoCamera: ImageVector
    get() {
        if (_SettingsVideoCamera != null) {
            return _SettingsVideoCamera!!
        }
        _SettingsVideoCamera = ImageVector.Builder(
            name = "SettingsVideoCamera",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(557f, 880f)
                quadTo(540f, 880f, 528.5f, 868.5f)
                quadTo(517f, 857f, 517f, 840f)
                lineTo(517f, 600f)
                quadTo(517f, 583f, 528.5f, 571.5f)
                quadTo(540f, 560f, 557f, 560f)
                lineTo(797f, 560f)
                quadTo(814f, 560f, 825.5f, 571.5f)
                quadTo(837f, 583f, 837f, 600f)
                lineTo(837f, 680f)
                lineTo(917f, 600f)
                lineTo(917f, 840f)
                lineTo(837f, 760f)
                lineTo(837f, 840f)
                quadTo(837f, 857f, 825.5f, 868.5f)
                quadTo(814f, 880f, 797f, 880f)
                lineTo(557f, 880f)
                close()
                moveTo(388f, 880f)
                lineTo(368f, 754f)
                quadTo(349f, 747f, 328f, 735f)
                quadTo(307f, 723f, 291f, 710f)
                lineTo(173f, 764f)
                lineTo(80f, 600f)
                lineTo(188f, 521f)
                quadTo(186f, 512f, 185.5f, 500.5f)
                quadTo(185f, 489f, 185f, 480f)
                quadTo(185f, 471f, 185.5f, 459.5f)
                quadTo(186f, 448f, 188f, 439f)
                lineTo(80f, 360f)
                lineTo(173f, 196f)
                lineTo(291f, 250f)
                quadTo(307f, 237f, 328f, 225f)
                quadTo(349f, 213f, 368f, 207f)
                lineTo(388f, 80f)
                lineTo(572f, 80f)
                lineTo(592f, 206f)
                quadTo(611f, 213f, 632.5f, 224.5f)
                quadTo(654f, 236f, 669f, 250f)
                lineTo(787f, 196f)
                lineTo(880f, 360f)
                lineTo(772f, 437f)
                quadTo(773f, 447f, 773.5f, 458.5f)
                quadTo(774f, 470f, 774f, 479f)
                lineTo(609f, 479f)
                quadTo(609f, 425f, 571.5f, 387.5f)
                quadTo(534f, 350f, 480.1f, 350f)
                quadTo(426.2f, 350f, 388.1f, 388.07f)
                quadTo(350f, 426.14f, 350f, 480f)
                quadTo(350f, 523f, 374f, 556f)
                quadTo(398f, 589f, 436f, 603f)
                lineTo(436f, 880f)
                lineTo(388f, 880f)
                close()
            }
        }.build()
        return _SettingsVideoCamera!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsVideoCamera: ImageVector? = null

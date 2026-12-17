package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SettingsAlert: ImageVector
    get() {
        if (_SettingsAlert != null) {
            return _SettingsAlert!!
        }
        _SettingsAlert = ImageVector.Builder(
            name = "SettingsAlert",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                quadTo(774f, 447f, 774.5f, 458.5f)
                quadTo(775f, 470f, 775f, 480f)
                quadTo(775f, 490f, 774.5f, 501f)
                quadTo(774f, 512f, 772f, 522f)
                lineTo(880f, 600f)
                lineTo(787f, 764f)
                lineTo(669f, 710f)
                quadTo(653f, 723f, 632.5f, 735.5f)
                quadTo(612f, 748f, 592f, 754f)
                lineTo(572f, 880f)
                lineTo(388f, 880f)
                close()
                moveTo(501.5f, 621.5f)
                quadTo(510f, 613f, 510f, 600f)
                quadTo(510f, 587f, 501.5f, 578.5f)
                quadTo(493f, 570f, 480f, 570f)
                quadTo(467f, 570f, 458.5f, 578.5f)
                quadTo(450f, 587f, 450f, 600f)
                quadTo(450f, 613f, 458.5f, 621.5f)
                quadTo(467f, 630f, 480f, 630f)
                quadTo(493f, 630f, 501.5f, 621.5f)
                close()
                moveTo(450f, 520f)
                lineTo(510f, 520f)
                lineTo(510f, 320f)
                lineTo(450f, 320f)
                lineTo(450f, 520f)
                close()
            }
        }.build()
        return _SettingsAlert!!
    }

@Suppress("ObjectPropertyName")
private var _SettingsAlert: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.PhoneMissed: ImageVector
    get() {
        if (_PhoneMissed != null) {
            return _PhoneMissed!!
        }
        _PhoneMissed = ImageVector.Builder(
            name = "PhoneMissed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(158f, 836f)
                lineTo(22f, 700f)
                lineTo(53f, 665f)
                quadTo(135f, 575f, 246.5f, 527.5f)
                quadTo(358f, 480f, 480f, 480f)
                quadTo(601f, 480f, 713f, 527.5f)
                quadTo(825f, 575f, 907f, 665f)
                lineTo(938f, 700f)
                lineTo(802f, 836f)
                lineTo(651f, 723f)
                lineTo(651f, 569f)
                quadTo(609f, 553f, 565.5f, 546.5f)
                quadTo(522f, 540f, 480f, 540f)
                quadTo(438f, 540f, 394.5f, 546.5f)
                quadTo(351f, 553f, 309f, 569f)
                lineTo(309f, 723f)
                lineTo(158f, 836f)
                close()
                moveTo(479f, 437f)
                lineTo(268f, 223f)
                lineTo(268f, 345f)
                lineTo(208f, 345f)
                lineTo(208f, 120f)
                lineTo(433f, 120f)
                lineTo(433f, 180f)
                lineTo(307f, 180f)
                lineTo(480f, 351f)
                lineTo(711f, 119f)
                lineTo(754f, 162f)
                lineTo(479f, 437f)
                close()
            }
        }.build()
        return _PhoneMissed!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneMissed: ImageVector? = null

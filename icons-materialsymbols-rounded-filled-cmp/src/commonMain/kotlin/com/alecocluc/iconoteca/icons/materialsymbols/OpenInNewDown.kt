package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.OpenInNewDown: ImageVector
    get() {
        if (_OpenInNewDown != null) {
            return _OpenInNewDown!!
        }
        _OpenInNewDown = ImageVector.Builder(
            name = "OpenInNewDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 490f)
                quadTo(840f, 502.75f, 831.32f, 511.37f)
                quadTo(822.65f, 520f, 809.82f, 520f)
                quadTo(797f, 520f, 788.5f, 511.37f)
                quadTo(780f, 502.75f, 780f, 490f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(490f, 780f)
                quadTo(502.75f, 780f, 511.38f, 788.68f)
                quadTo(520f, 797.35f, 520f, 810.18f)
                quadTo(520f, 823f, 511.38f, 831.5f)
                quadTo(502.75f, 840f, 490f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(738f, 780f)
                lineTo(377f, 419f)
                quadTo(368f, 410f, 368f, 398f)
                quadTo(368f, 386f, 377f, 377f)
                quadTo(386f, 368f, 398f, 368f)
                quadTo(410f, 368f, 419f, 377f)
                lineTo(780f, 737f)
                lineTo(780f, 610f)
                quadTo(780f, 597.25f, 788.68f, 588.62f)
                quadTo(797.35f, 580f, 810.18f, 580f)
                quadTo(823f, 580f, 831.5f, 588.62f)
                quadTo(840f, 597.25f, 840f, 610f)
                lineTo(840f, 810f)
                quadTo(840f, 822.75f, 831.38f, 831.37f)
                quadTo(822.75f, 840f, 810f, 840f)
                lineTo(610f, 840f)
                quadTo(597.25f, 840f, 588.63f, 831.32f)
                quadTo(580f, 822.65f, 580f, 809.82f)
                quadTo(580f, 797f, 588.63f, 788.5f)
                quadTo(597.25f, 780f, 610f, 780f)
                lineTo(738f, 780f)
                close()
            }
        }.build()
        return _OpenInNewDown!!
    }

@Suppress("ObjectPropertyName")
private var _OpenInNewDown: ImageVector? = null

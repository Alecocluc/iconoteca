package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.NewWindow: ImageVector
    get() {
        if (_NewWindow != null) {
            return _NewWindow!!
        }
        _NewWindow = ImageVector.Builder(
            name = "NewWindow",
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
                lineTo(450f, 120f)
                quadTo(462.75f, 120f, 471.38f, 128.68f)
                quadTo(480f, 137.35f, 480f, 150.18f)
                quadTo(480f, 163f, 471.38f, 171.5f)
                quadTo(462.75f, 180f, 450f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 510f)
                quadTo(780f, 497.25f, 788.68f, 488.62f)
                quadTo(797.35f, 480f, 810.18f, 480f)
                quadTo(823f, 480f, 831.5f, 488.62f)
                quadTo(840f, 497.25f, 840f, 510f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(660f, 300f)
                lineTo(570f, 300f)
                quadTo(557.25f, 300f, 548.63f, 291.32f)
                quadTo(540f, 282.65f, 540f, 269.82f)
                quadTo(540f, 257f, 548.63f, 248.5f)
                quadTo(557.25f, 240f, 570f, 240f)
                lineTo(660f, 240f)
                lineTo(660f, 150f)
                quadTo(660f, 137.25f, 668.68f, 128.62f)
                quadTo(677.35f, 120f, 690.18f, 120f)
                quadTo(703f, 120f, 711.5f, 128.62f)
                quadTo(720f, 137.25f, 720f, 150f)
                lineTo(720f, 240f)
                lineTo(810f, 240f)
                quadTo(822.75f, 240f, 831.38f, 248.68f)
                quadTo(840f, 257.35f, 840f, 270.18f)
                quadTo(840f, 283f, 831.38f, 291.5f)
                quadTo(822.75f, 300f, 810f, 300f)
                lineTo(720f, 300f)
                lineTo(720f, 390f)
                quadTo(720f, 402.75f, 711.32f, 411.37f)
                quadTo(702.65f, 420f, 689.82f, 420f)
                quadTo(677f, 420f, 668.5f, 411.37f)
                quadTo(660f, 402.75f, 660f, 390f)
                lineTo(660f, 300f)
                close()
            }
        }.build()
        return _NewWindow!!
    }

@Suppress("ObjectPropertyName")
private var _NewWindow: ImageVector? = null

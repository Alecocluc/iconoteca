package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TextUp: ImageVector
    get() {
        if (_TextUp != null) {
            return _TextUp!!
        }
        _TextUp = ImageVector.Builder(
            name = "TextUp",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(470f, 760f)
                quadTo(457f, 760f, 448.5f, 751.5f)
                quadTo(440f, 743f, 440f, 730f)
                quadTo(440f, 717f, 448.5f, 708.5f)
                quadTo(457f, 700f, 470f, 700f)
                lineTo(810f, 700f)
                quadTo(823f, 700f, 831.5f, 708.5f)
                quadTo(840f, 717f, 840f, 730f)
                quadTo(840f, 743f, 831.5f, 751.5f)
                quadTo(823f, 760f, 810f, 760f)
                lineTo(470f, 760f)
                close()
                moveTo(618.5f, 591.5f)
                quadTo(610f, 583f, 610f, 570f)
                lineTo(610f, 314f)
                lineTo(557f, 367f)
                quadTo(548f, 376f, 536f, 376f)
                quadTo(524f, 376f, 515f, 367f)
                quadTo(506f, 358f, 506f, 346f)
                quadTo(506f, 334f, 515f, 325f)
                lineTo(619f, 221f)
                quadTo(628f, 212f, 640f, 212f)
                quadTo(652f, 212f, 661f, 221f)
                lineTo(765f, 325f)
                quadTo(774f, 334f, 774f, 346f)
                quadTo(774f, 358f, 765f, 367f)
                quadTo(756f, 376f, 744f, 376f)
                quadTo(732f, 376f, 723f, 367f)
                lineTo(670f, 314f)
                lineTo(670f, 570f)
                quadTo(670f, 583f, 661.5f, 591.5f)
                quadTo(653f, 600f, 640f, 600f)
                quadTo(627f, 600f, 618.5f, 591.5f)
                close()
                moveTo(150f, 600f)
                quadTo(139f, 600f, 133f, 591f)
                quadTo(127f, 582f, 131f, 572f)
                lineTo(262f, 252f)
                quadTo(264f, 247f, 269f, 243.5f)
                quadTo(274f, 240f, 280f, 240f)
                lineTo(296f, 240f)
                quadTo(302f, 240f, 307f, 243.5f)
                quadTo(312f, 247f, 314f, 252f)
                lineTo(445f, 572f)
                quadTo(449f, 582f, 443f, 591f)
                quadTo(437f, 600f, 426f, 600f)
                quadTo(420f, 600f, 414.5f, 596.5f)
                quadTo(409f, 593f, 407f, 587f)
                lineTo(373f, 500f)
                lineTo(203f, 500f)
                lineTo(169f, 587f)
                quadTo(167f, 593f, 161.5f, 596.5f)
                quadTo(156f, 600f, 150f, 600f)
                close()
                moveTo(217f, 464f)
                lineTo(359f, 464f)
                lineTo(290f, 286f)
                lineTo(286f, 286f)
                lineTo(217f, 464f)
                close()
            }
        }.build()
        return _TextUp!!
    }

@Suppress("ObjectPropertyName")
private var _TextUp: ImageVector? = null

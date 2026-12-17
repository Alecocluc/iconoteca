package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.DesktopPortrait: ImageVector
    get() {
        if (_DesktopPortrait != null) {
            return _DesktopPortrait!!
        }
        _DesktopPortrait = ImageVector.Builder(
            name = "DesktopPortrait",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(470f, 720f)
                lineTo(610f, 720f)
                quadTo(622.75f, 720f, 631.38f, 711.37f)
                quadTo(640f, 702.75f, 640f, 690f)
                lineTo(640f, 390f)
                quadTo(640f, 377.25f, 631.38f, 368.62f)
                quadTo(622.75f, 360f, 610f, 360f)
                lineTo(470f, 360f)
                quadTo(457.25f, 360f, 448.63f, 368.62f)
                quadTo(440f, 377.25f, 440f, 390f)
                lineTo(440f, 690f)
                quadTo(440f, 702.75f, 448.63f, 711.37f)
                quadTo(457.25f, 720f, 470f, 720f)
                close()
                moveTo(354f, 594f)
                quadTo(360f, 588f, 360f, 580f)
                lineTo(360f, 300f)
                quadTo(360f, 292f, 366f, 286f)
                quadTo(372f, 280f, 380f, 280f)
                lineTo(480f, 280f)
                quadTo(488f, 280f, 494f, 274f)
                quadTo(500f, 268f, 500f, 260f)
                quadTo(500f, 252f, 494f, 246f)
                quadTo(488f, 240f, 480f, 240f)
                lineTo(380f, 240f)
                quadTo(355.25f, 240f, 337.63f, 257.62f)
                quadTo(320f, 275.25f, 320f, 300f)
                lineTo(320f, 580f)
                quadTo(320f, 588f, 326f, 594f)
                quadTo(332f, 600f, 340f, 600f)
                quadTo(348f, 600f, 354f, 594f)
                close()
                moveTo(800f, 820f)
                quadTo(800f, 844f, 782f, 862f)
                quadTo(764f, 880f, 740f, 880f)
                lineTo(220f, 880f)
                quadTo(196f, 880f, 178f, 862f)
                quadTo(160f, 844f, 160f, 820f)
                lineTo(160f, 140f)
                quadTo(160f, 116f, 178f, 98f)
                quadTo(196f, 80f, 220f, 80f)
                lineTo(740f, 80f)
                quadTo(764f, 80f, 782f, 98f)
                quadTo(800f, 116f, 800f, 140f)
                lineTo(800f, 820f)
                close()
                moveTo(740f, 820f)
                lineTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(220f, 820f)
                lineTo(740f, 820f)
                close()
                moveTo(740f, 140f)
                lineTo(220f, 140f)
                lineTo(740f, 140f)
                close()
            }
        }.build()
        return _DesktopPortrait!!
    }

@Suppress("ObjectPropertyName")
private var _DesktopPortrait: ImageVector? = null

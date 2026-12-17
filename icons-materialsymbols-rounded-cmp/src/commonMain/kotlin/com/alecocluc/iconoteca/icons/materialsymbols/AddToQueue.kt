package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.AddToQueue: ImageVector
    get() {
        if (_AddToQueue != null) {
            return _AddToQueue!!
        }
        _AddToQueue = ImageVector.Builder(
            name = "AddToQueue",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 470f)
                lineTo(450f, 570f)
                quadTo(450f, 582.75f, 458.68f, 591.37f)
                quadTo(467.35f, 600f, 480.18f, 600f)
                quadTo(493f, 600f, 501.5f, 591.37f)
                quadTo(510f, 582.75f, 510f, 570f)
                lineTo(510f, 470f)
                lineTo(610f, 470f)
                quadTo(622.75f, 470f, 631.38f, 461.32f)
                quadTo(640f, 452.65f, 640f, 439.82f)
                quadTo(640f, 427f, 631.38f, 418.5f)
                quadTo(622.75f, 410f, 610f, 410f)
                lineTo(510f, 410f)
                lineTo(510f, 310f)
                quadTo(510f, 297.25f, 501.32f, 288.62f)
                quadTo(492.65f, 280f, 479.82f, 280f)
                quadTo(467f, 280f, 458.5f, 288.62f)
                quadTo(450f, 297.25f, 450f, 310f)
                lineTo(450f, 410f)
                lineTo(350f, 410f)
                quadTo(337.25f, 410f, 328.63f, 418.68f)
                quadTo(320f, 427.35f, 320f, 440.18f)
                quadTo(320f, 453f, 328.63f, 461.5f)
                quadTo(337.25f, 470f, 350f, 470f)
                lineTo(450f, 470f)
                close()
                moveTo(140f, 760f)
                quadTo(116f, 760f, 98f, 742f)
                quadTo(80f, 724f, 80f, 700f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 700f)
                quadTo(880f, 724f, 862f, 742f)
                quadTo(844f, 760f, 820f, 760f)
                lineTo(630f, 760f)
                lineTo(630f, 810f)
                quadTo(630f, 822.75f, 621.38f, 831.37f)
                quadTo(612.75f, 840f, 600f, 840f)
                lineTo(360f, 840f)
                quadTo(347.25f, 840f, 338.63f, 831.37f)
                quadTo(330f, 822.75f, 330f, 810f)
                lineTo(330f, 760f)
                lineTo(140f, 760f)
                close()
                moveTo(140f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                close()
                moveTo(140f, 700f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                close()
            }
        }.build()
        return _AddToQueue!!
    }

@Suppress("ObjectPropertyName")
private var _AddToQueue: ImageVector? = null

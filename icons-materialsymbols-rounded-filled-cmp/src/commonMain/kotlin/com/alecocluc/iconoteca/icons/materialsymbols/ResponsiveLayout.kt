package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ResponsiveLayout: ImageVector
    get() {
        if (_ResponsiveLayout != null) {
            return _ResponsiveLayout!!
        }
        _ResponsiveLayout = ImageVector.Builder(
            name = "ResponsiveLayout",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(655f, 840f)
                quadTo(642.25f, 840f, 633.63f, 831.37f)
                quadTo(625f, 822.75f, 625f, 810f)
                lineTo(625f, 395f)
                quadTo(625f, 370.25f, 607.38f, 352.62f)
                quadTo(589.75f, 335f, 565f, 335f)
                lineTo(403f, 335f)
                quadTo(390.25f, 335f, 381.63f, 326.37f)
                quadTo(373f, 317.75f, 373f, 305f)
                lineTo(373f, 150f)
                quadTo(373f, 137.25f, 381.63f, 128.62f)
                quadTo(390.25f, 120f, 403f, 120f)
                lineTo(810f, 120f)
                quadTo(822.75f, 120f, 831.38f, 128.62f)
                quadTo(840f, 137.25f, 840f, 150f)
                lineTo(840f, 810f)
                quadTo(840f, 822.75f, 831.38f, 831.37f)
                quadTo(822.75f, 840f, 810f, 840f)
                lineTo(655f, 840f)
                close()
                moveTo(403f, 840f)
                quadTo(390.25f, 840f, 381.63f, 831.37f)
                quadTo(373f, 822.75f, 373f, 810f)
                lineTo(373f, 425f)
                quadTo(373f, 412.25f, 381.63f, 403.62f)
                quadTo(390.25f, 395f, 403f, 395f)
                lineTo(535f, 395f)
                quadTo(547.75f, 395f, 556.38f, 403.62f)
                quadTo(565f, 412.25f, 565f, 425f)
                lineTo(565f, 810f)
                quadTo(565f, 822.75f, 556.38f, 831.37f)
                quadTo(547.75f, 840f, 535f, 840f)
                lineTo(403f, 840f)
                close()
                moveTo(150f, 840f)
                quadTo(137.25f, 840f, 128.63f, 831.37f)
                quadTo(120f, 822.75f, 120f, 810f)
                lineTo(120f, 425f)
                quadTo(120f, 412.25f, 128.63f, 403.62f)
                quadTo(137.25f, 395f, 150f, 395f)
                lineTo(283f, 395f)
                quadTo(295.75f, 395f, 304.38f, 403.62f)
                quadTo(313f, 412.25f, 313f, 425f)
                lineTo(313f, 810f)
                quadTo(313f, 822.75f, 304.38f, 831.37f)
                quadTo(295.75f, 840f, 283f, 840f)
                lineTo(150f, 840f)
                close()
            }
        }.build()
        return _ResponsiveLayout!!
    }

@Suppress("ObjectPropertyName")
private var _ResponsiveLayout: ImageVector? = null

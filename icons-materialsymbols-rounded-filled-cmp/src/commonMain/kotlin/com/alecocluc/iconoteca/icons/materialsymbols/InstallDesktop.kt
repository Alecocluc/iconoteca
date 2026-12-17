package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.InstallDesktop: ImageVector
    get() {
        if (_InstallDesktop != null) {
            return _InstallDesktop!!
        }
        _InstallDesktop = ImageVector.Builder(
            name = "InstallDesktop",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(330f, 810f)
                lineTo(330f, 760f)
                lineTo(140f, 760f)
                quadTo(116f, 760f, 98f, 742f)
                quadTo(80f, 724f, 80f, 700f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(470f, 120f)
                quadTo(482.75f, 120f, 491.38f, 128.68f)
                quadTo(500f, 137.35f, 500f, 150.18f)
                quadTo(500f, 163f, 491.38f, 171.5f)
                quadTo(482.75f, 180f, 470f, 180f)
                lineTo(140f, 180f)
                lineTo(140f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 590f)
                quadTo(820f, 577.25f, 828.68f, 568.62f)
                quadTo(837.35f, 560f, 850.18f, 560f)
                quadTo(863f, 560f, 871.5f, 568.62f)
                quadTo(880f, 577.25f, 880f, 590f)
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
                close()
                moveTo(650f, 432f)
                lineTo(650f, 150f)
                quadTo(650f, 137.25f, 658.68f, 128.62f)
                quadTo(667.35f, 120f, 680.18f, 120f)
                quadTo(693f, 120f, 701.5f, 128.62f)
                quadTo(710f, 137.25f, 710f, 150f)
                lineTo(710f, 432f)
                lineTo(803f, 339f)
                quadTo(812f, 330f, 824f, 330f)
                quadTo(836f, 330f, 845f, 339f)
                quadTo(854f, 348f, 854f, 360f)
                quadTo(854f, 372f, 845f, 381f)
                lineTo(701f, 525f)
                quadTo(692f, 534f, 680f, 534f)
                quadTo(668f, 534f, 659f, 525f)
                lineTo(515f, 381f)
                quadTo(506f, 372f, 506f, 360f)
                quadTo(506f, 348f, 515f, 339f)
                quadTo(524f, 330f, 536f, 330f)
                quadTo(548f, 330f, 557f, 339f)
                lineTo(650f, 432f)
                close()
            }
        }.build()
        return _InstallDesktop!!
    }

@Suppress("ObjectPropertyName")
private var _InstallDesktop: ImageVector? = null

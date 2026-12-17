package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.OpenInBrowser: ImageVector
    get() {
        if (_OpenInBrowser != null) {
            return _OpenInBrowser!!
        }
        _OpenInBrowser = ImageVector.Builder(
            name = "OpenInBrowser",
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
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(600f, 840f)
                quadTo(587f, 840f, 578.5f, 831.5f)
                quadTo(570f, 823f, 570f, 810f)
                quadTo(570f, 797f, 578.5f, 788.5f)
                quadTo(587f, 780f, 600f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 240f)
                lineTo(180f, 240f)
                lineTo(180f, 780f)
                lineTo(360f, 780f)
                quadTo(373f, 780f, 381.5f, 788.5f)
                quadTo(390f, 797f, 390f, 810f)
                quadTo(390f, 823f, 381.5f, 831.5f)
                quadTo(373f, 840f, 360f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(450f, 810f)
                lineTo(450f, 556f)
                lineTo(388f, 618f)
                quadTo(379f, 627f, 367f, 627f)
                quadTo(355f, 627f, 346f, 618f)
                quadTo(337f, 609f, 337f, 596.5f)
                quadTo(337f, 584f, 346f, 575f)
                lineTo(459f, 461f)
                quadTo(464f, 456f, 469f, 454f)
                quadTo(474f, 452f, 480f, 452f)
                quadTo(486f, 452f, 491f, 454f)
                quadTo(496f, 456f, 501f, 461f)
                lineTo(615f, 575f)
                quadTo(624f, 584f, 624f, 596f)
                quadTo(624f, 608f, 615f, 617f)
                quadTo(606f, 626f, 593.5f, 626f)
                quadTo(581f, 626f, 572f, 617f)
                lineTo(510f, 556f)
                lineTo(510f, 810f)
                quadTo(510f, 823f, 501.5f, 831.5f)
                quadTo(493f, 840f, 480f, 840f)
                quadTo(467f, 840f, 458.5f, 831.5f)
                quadTo(450f, 823f, 450f, 810f)
                close()
            }
        }.build()
        return _OpenInBrowser!!
    }

@Suppress("ObjectPropertyName")
private var _OpenInBrowser: ImageVector? = null

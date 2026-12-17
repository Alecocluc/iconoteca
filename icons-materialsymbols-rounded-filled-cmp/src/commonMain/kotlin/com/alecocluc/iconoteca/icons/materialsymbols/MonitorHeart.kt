package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MonitorHeart: ImageVector
    get() {
        if (_MonitorHeart != null) {
            return _MonitorHeart!!
        }
        _MonitorHeart = ImageVector.Builder(
            name = "MonitorHeart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 540f)
                quadTo(80f, 527f, 88.5f, 518.5f)
                quadTo(97f, 510f, 110f, 510f)
                lineTo(301f, 510f)
                lineTo(373f, 654f)
                quadTo(377f, 662f, 384.5f, 666f)
                quadTo(392f, 670f, 400f, 670f)
                quadTo(408f, 670f, 415.5f, 666f)
                quadTo(423f, 662f, 427f, 654f)
                lineTo(560f, 388f)
                lineTo(613f, 494f)
                quadTo(617f, 502f, 624.5f, 506f)
                quadTo(632f, 510f, 640f, 510f)
                lineTo(850f, 510f)
                quadTo(863f, 510f, 871.5f, 518.5f)
                quadTo(880f, 527f, 880f, 540f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 420f)
                quadTo(880f, 433f, 871.5f, 441.5f)
                quadTo(863f, 450f, 850f, 450f)
                lineTo(659f, 450f)
                lineTo(587f, 307f)
                quadTo(583f, 299f, 575.5f, 295.5f)
                quadTo(568f, 292f, 560f, 292f)
                quadTo(552f, 292f, 544.5f, 295.5f)
                quadTo(537f, 299f, 533f, 307f)
                lineTo(400f, 572f)
                lineTo(347f, 466f)
                quadTo(343f, 458f, 335.5f, 454f)
                quadTo(328f, 450f, 320f, 450f)
                lineTo(110f, 450f)
                quadTo(97f, 450f, 88.5f, 441.5f)
                quadTo(80f, 433f, 80f, 420f)
                lineTo(80f, 220f)
                close()
            }
        }.build()
        return _MonitorHeart!!
    }

@Suppress("ObjectPropertyName")
private var _MonitorHeart: ImageVector? = null

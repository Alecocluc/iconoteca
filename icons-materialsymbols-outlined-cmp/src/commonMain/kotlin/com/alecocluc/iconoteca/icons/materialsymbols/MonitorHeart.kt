package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MonitorHeart: ImageVector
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
                moveTo(80f, 390f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 390f)
                lineTo(820f, 390f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 390f)
                lineTo(80f, 390f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 570f)
                lineTo(140f, 570f)
                lineTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 570f)
                lineTo(880f, 570f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(415.6f, 666f)
                quadTo(423.2f, 662f, 427f, 654f)
                lineTo(560f, 388f)
                lineTo(613f, 494f)
                quadTo(616.75f, 502f, 624.25f, 506f)
                quadTo(631.75f, 510f, 640f, 510f)
                lineTo(880f, 510f)
                lineTo(880f, 450f)
                lineTo(659f, 450f)
                lineTo(587f, 307f)
                quadTo(583.28f, 298.75f, 575.83f, 295.37f)
                quadTo(568.38f, 292f, 560.19f, 292f)
                quadTo(552f, 292f, 544.4f, 295.37f)
                quadTo(536.8f, 298.75f, 533f, 307f)
                lineTo(400f, 572f)
                lineTo(347f, 466f)
                quadTo(343.25f, 458f, 335.75f, 454f)
                quadTo(328.25f, 450f, 320f, 450f)
                lineTo(80f, 450f)
                lineTo(80f, 510f)
                lineTo(301f, 510f)
                lineTo(373f, 654f)
                quadTo(376.72f, 662f, 384.17f, 666f)
                quadTo(391.62f, 670f, 399.81f, 670f)
                quadTo(408f, 670f, 415.6f, 666f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _MonitorHeart!!
    }

@Suppress("ObjectPropertyName")
private var _MonitorHeart: ImageVector? = null

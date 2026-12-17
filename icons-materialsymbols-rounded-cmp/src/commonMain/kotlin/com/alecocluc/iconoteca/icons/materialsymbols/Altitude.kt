package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Altitude: ImageVector
    get() {
        if (_Altitude != null) {
            return _Altitude!!
        }
        _Altitude = ImageVector.Builder(
            name = "Altitude",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(738.5f, 461.37f)
                quadTo(730f, 452.75f, 730f, 440f)
                lineTo(730f, 289f)
                lineTo(676f, 341f)
                quadTo(667.81f, 349.25f, 655.91f, 349.62f)
                quadTo(644f, 350f, 635.13f, 340.95f)
                quadTo(627f, 332.65f, 627f, 319.82f)
                quadTo(627f, 307f, 635f, 299f)
                lineTo(739f, 195f)
                quadTo(748f, 186f, 760f, 186f)
                quadTo(772f, 186f, 781f, 195f)
                lineTo(885f, 299f)
                quadTo(894f, 308f, 894f, 320f)
                quadTo(894f, 332f, 884.95f, 341f)
                quadTo(875.89f, 350f, 863.45f, 350f)
                quadTo(851f, 350f, 842f, 341f)
                lineTo(790f, 289f)
                lineTo(790f, 440f)
                quadTo(790f, 452.75f, 781.32f, 461.37f)
                quadTo(772.65f, 470f, 759.82f, 470f)
                quadTo(747f, 470f, 738.5f, 461.37f)
                close()
                moveTo(100f, 880f)
                quadTo(81.38f, 880f, 73.19f, 863.5f)
                quadTo(65f, 847f, 76f, 832f)
                lineTo(256f, 592f)
                quadTo(260.5f, 586f, 266.88f, 583f)
                quadTo(273.25f, 580f, 280f, 580f)
                quadTo(286.75f, 580f, 293.13f, 583f)
                quadTo(299.5f, 586f, 304f, 592f)
                lineTo(475f, 820f)
                lineTo(800f, 820f)
                lineTo(560f, 501f)
                lineTo(459f, 635f)
                quadTo(450f, 647.24f, 438f, 647.62f)
                quadTo(426f, 648f, 417f, 641.2f)
                quadTo(408f, 634.41f, 405f, 622.7f)
                quadTo(402f, 611f, 411f, 599f)
                lineTo(536f, 432f)
                quadTo(540.54f, 426f, 546.96f, 423f)
                quadTo(553.39f, 420f, 560.2f, 420f)
                quadTo(567f, 420f, 573f, 423f)
                quadTo(579f, 426f, 584f, 432f)
                lineTo(884f, 832f)
                quadTo(895f, 847f, 886.81f, 863.5f)
                quadTo(878.62f, 880f, 860f, 880f)
                lineTo(100f, 880f)
                close()
                moveTo(475f, 820f)
                close()
            }
        }.build()
        return _Altitude!!
    }

@Suppress("ObjectPropertyName")
private var _Altitude: ImageVector? = null

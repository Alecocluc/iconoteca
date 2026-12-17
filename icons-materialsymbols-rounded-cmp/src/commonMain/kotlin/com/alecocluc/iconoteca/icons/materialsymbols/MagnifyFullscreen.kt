package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MagnifyFullscreen: ImageVector
    get() {
        if (_MagnifyFullscreen != null) {
            return _MagnifyFullscreen!!
        }
        _MagnifyFullscreen = ImageVector.Builder(
            name = "MagnifyFullscreen",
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
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(570f, 470f)
                lineTo(570f, 530f)
                quadTo(570f, 542.75f, 578.68f, 551.37f)
                quadTo(587.35f, 560f, 600.18f, 560f)
                quadTo(613f, 560f, 621.5f, 551.37f)
                quadTo(630f, 542.75f, 630f, 530f)
                lineTo(630f, 470f)
                lineTo(690f, 470f)
                quadTo(702.75f, 470f, 711.38f, 461.32f)
                quadTo(720f, 452.65f, 720f, 439.82f)
                quadTo(720f, 427f, 711.38f, 418.5f)
                quadTo(702.75f, 410f, 690f, 410f)
                lineTo(630f, 410f)
                lineTo(630f, 350f)
                quadTo(630f, 337.25f, 621.32f, 328.62f)
                quadTo(612.65f, 320f, 599.82f, 320f)
                quadTo(587f, 320f, 578.5f, 328.62f)
                quadTo(570f, 337.25f, 570f, 350f)
                lineTo(570f, 410f)
                lineTo(510f, 410f)
                quadTo(497.25f, 410f, 488.63f, 418.68f)
                quadTo(480f, 427.35f, 480f, 440.18f)
                quadTo(480f, 453f, 488.63f, 461.5f)
                quadTo(497.25f, 470f, 510f, 470f)
                lineTo(570f, 470f)
                close()
            }
        }.build()
        return _MagnifyFullscreen!!
    }

@Suppress("ObjectPropertyName")
private var _MagnifyFullscreen: ImageVector? = null

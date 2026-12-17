package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MovingBeds: ImageVector
    get() {
        if (_MovingBeds != null) {
            return _MovingBeds!!
        }
        _MovingBeds = ImageVector.Builder(
            name = "MovingBeds",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 880f)
                lineTo(80f, 80f)
                lineTo(600f, 80f)
                lineTo(600f, 880f)
                lineTo(80f, 880f)
                close()
                moveTo(140f, 435f)
                quadTo(160f, 418f, 185.5f, 409f)
                quadTo(211f, 400f, 240f, 400f)
                lineTo(440f, 400f)
                quadTo(469f, 400f, 494.5f, 409f)
                quadTo(520f, 418f, 540f, 435f)
                lineTo(540f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 435f)
                close()
                moveTo(290.5f, 329.41f)
                quadTo(270f, 308.82f, 270f, 279.91f)
                quadTo(270f, 251f, 290.59f, 230.5f)
                quadTo(311.18f, 210f, 340.09f, 210f)
                quadTo(369f, 210f, 389.5f, 230.59f)
                quadTo(410f, 251.18f, 410f, 280.09f)
                quadTo(410f, 309f, 389.41f, 329.5f)
                quadTo(368.82f, 350f, 339.91f, 350f)
                quadTo(311f, 350f, 290.5f, 329.41f)
                close()
                moveTo(780f, 620f)
                lineTo(738f, 578f)
                lineTo(805f, 510f)
                lineTo(640f, 510f)
                lineTo(640f, 450f)
                lineTo(805f, 450f)
                lineTo(738f, 382f)
                lineTo(780f, 340f)
                lineTo(920f, 480f)
                lineTo(780f, 620f)
                close()
                moveTo(140f, 820f)
                lineTo(540f, 820f)
                lineTo(540f, 560f)
                quadTo(540f, 518f, 511f, 489f)
                quadTo(482f, 460f, 440f, 460f)
                lineTo(240f, 460f)
                quadTo(198f, 460f, 169f, 489f)
                quadTo(140f, 518f, 140f, 560f)
                lineTo(140f, 820f)
                close()
                moveTo(310f, 750f)
                lineTo(370f, 750f)
                lineTo(370f, 670f)
                lineTo(450f, 670f)
                lineTo(450f, 610f)
                lineTo(370f, 610f)
                lineTo(370f, 530f)
                lineTo(310f, 530f)
                lineTo(310f, 610f)
                lineTo(230f, 610f)
                lineTo(230f, 670f)
                lineTo(310f, 670f)
                lineTo(310f, 750f)
                close()
                moveTo(140f, 820f)
                lineTo(540f, 820f)
                lineTo(140f, 820f)
                close()
            }
        }.build()
        return _MovingBeds!!
    }

@Suppress("ObjectPropertyName")
private var _MovingBeds: ImageVector? = null

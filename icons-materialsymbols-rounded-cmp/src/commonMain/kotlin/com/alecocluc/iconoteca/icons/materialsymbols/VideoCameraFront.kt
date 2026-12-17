package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.VideoCameraFront: ImageVector
    get() {
        if (_VideoCameraFront != null) {
            return _VideoCameraFront!!
        }
        _VideoCameraFront = ImageVector.Builder(
            name = "VideoCameraFront",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 642f)
                lineTo(568f, 642f)
                lineTo(568f, 621f)
                quadTo(568f, 575f, 523f, 548.5f)
                quadTo(478f, 522f, 400f, 522f)
                quadTo(322f, 522f, 277f, 548.5f)
                quadTo(232f, 575f, 232f, 621f)
                lineTo(232f, 642f)
                close()
                moveTo(400f, 467f)
                quadTo(435f, 467f, 457.5f, 444.5f)
                quadTo(480f, 422f, 480f, 387f)
                quadTo(480f, 352f, 457.5f, 329.5f)
                quadTo(435f, 307f, 400f, 307f)
                quadTo(365f, 307f, 342.5f, 329.5f)
                quadTo(320f, 352f, 320f, 387f)
                quadTo(320f, 422f, 342.5f, 444.5f)
                quadTo(365f, 467f, 400f, 467f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(660f, 160f)
                quadTo(684f, 160f, 702f, 178f)
                quadTo(720f, 196f, 720f, 220f)
                lineTo(720f, 435f)
                lineTo(854f, 301f)
                quadTo(861f, 294f, 870.5f, 297.54f)
                quadTo(880f, 301.08f, 880f, 311f)
                lineTo(880f, 649f)
                quadTo(880f, 658.92f, 870.5f, 662.46f)
                quadTo(861f, 666f, 854f, 659f)
                lineTo(720f, 525f)
                lineTo(720f, 740f)
                quadTo(720f, 764f, 702f, 782f)
                quadTo(684f, 800f, 660f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(660f, 740f)
                lineTo(660f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
            }
        }.build()
        return _VideoCameraFront!!
    }

@Suppress("ObjectPropertyName")
private var _VideoCameraFront: ImageVector? = null

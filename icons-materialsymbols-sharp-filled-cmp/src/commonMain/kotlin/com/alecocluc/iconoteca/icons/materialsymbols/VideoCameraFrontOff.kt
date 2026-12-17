package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.VideoCameraFrontOff: ImageVector
    get() {
        if (_VideoCameraFrontOff != null) {
            return _VideoCameraFrontOff!!
        }
        _VideoCameraFrontOff = ImageVector.Builder(
            name = "VideoCameraFrontOff",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(880f, 685f)
                lineTo(720f, 525f)
                lineTo(720f, 636f)
                lineTo(244f, 160f)
                lineTo(720f, 160f)
                lineTo(720f, 435f)
                lineTo(880f, 275f)
                lineTo(880f, 685f)
                close()
                moveTo(848f, 933f)
                lineTo(39f, 124f)
                lineTo(81f, 82f)
                lineTo(890f, 891f)
                lineTo(848f, 933f)
                close()
                moveTo(159f, 160f)
                lineTo(720f, 721f)
                lineTo(720f, 800f)
                lineTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(159f, 160f)
                close()
                moveTo(232f, 642f)
                lineTo(568f, 642f)
                lineTo(568f, 621f)
                quadTo(568f, 575f, 523f, 548.5f)
                quadTo(478f, 522f, 400f, 522f)
                quadTo(322f, 522f, 277f, 548.5f)
                quadTo(232f, 575f, 232f, 621f)
                lineTo(232f, 642f)
                close()
            }
        }.build()
        return _VideoCameraFrontOff!!
    }

@Suppress("ObjectPropertyName")
private var _VideoCameraFrontOff: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LineAxis: ImageVector
    get() {
        if (_LineAxis != null) {
            return _LineAxis!!
        }
        _LineAxis = ImageVector.Builder(
            name = "LineAxis",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(117f, 706f)
                lineTo(351f, 472f)
                quadTo(368f, 455f, 393.5f, 454.5f)
                quadTo(419f, 454f, 436f, 472f)
                lineTo(554f, 590f)
                lineTo(647f, 486f)
                lineTo(398f, 248f)
                lineTo(163f, 483f)
                quadTo(153f, 493f, 140f, 493f)
                quadTo(127f, 493f, 117f, 483f)
                quadTo(107f, 473f, 107f, 460f)
                quadTo(107f, 447f, 117f, 437f)
                lineTo(353f, 201f)
                quadTo(370f, 184f, 394f, 184f)
                quadTo(418f, 184f, 436f, 201f)
                lineTo(687f, 440f)
                lineTo(832f, 278f)
                quadTo(840f, 269f, 852.5f, 268f)
                quadTo(865f, 267f, 874f, 276f)
                quadTo(882f, 284f, 882.5f, 296f)
                quadTo(883f, 308f, 875f, 317f)
                lineTo(730f, 481f)
                lineTo(871f, 616f)
                quadTo(880f, 625f, 880f, 637.5f)
                quadTo(880f, 650f, 871f, 659f)
                quadTo(862f, 668f, 850f, 667.5f)
                quadTo(838f, 667f, 829f, 659f)
                lineTo(690f, 527f)
                lineTo(596f, 633f)
                quadTo(579f, 653f, 553f, 653f)
                quadTo(527f, 653f, 509f, 635f)
                lineTo(394f, 521f)
                lineTo(163f, 752f)
                quadTo(153f, 762f, 140f, 762f)
                quadTo(127f, 762f, 117f, 752f)
                quadTo(107f, 742f, 107f, 729f)
                quadTo(107f, 716f, 117f, 706f)
                close()
            }
        }.build()
        return _LineAxis!!
    }

@Suppress("ObjectPropertyName")
private var _LineAxis: ImageVector? = null

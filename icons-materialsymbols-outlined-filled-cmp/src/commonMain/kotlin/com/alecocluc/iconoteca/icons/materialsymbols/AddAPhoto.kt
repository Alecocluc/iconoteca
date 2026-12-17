package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.AddAPhoto: ImageVector
    get() {
        if (_AddAPhoto != null) {
            return _AddAPhoto!!
        }
        _AddAPhoto = ImageVector.Builder(
            name = "AddAPhoto",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(780f, 266f)
                lineTo(780f, 180f)
                lineTo(694f, 180f)
                lineTo(694f, 120f)
                lineTo(780f, 120f)
                lineTo(780f, 33f)
                lineTo(840f, 33f)
                lineTo(840f, 120f)
                lineTo(927f, 120f)
                lineTo(927f, 180f)
                lineTo(840f, 180f)
                lineTo(840f, 266f)
                lineTo(780f, 266f)
                close()
                moveTo(440f, 693f)
                quadTo(512f, 693f, 561f, 644f)
                quadTo(610f, 595f, 610f, 523f)
                quadTo(610f, 450f, 561f, 401.5f)
                quadTo(512f, 353f, 440f, 353f)
                quadTo(367f, 353f, 318.5f, 401.5f)
                quadTo(270f, 450f, 270f, 523f)
                quadTo(270f, 595f, 318.5f, 644f)
                quadTo(367f, 693f, 440f, 693f)
                close()
                moveTo(440f, 633f)
                quadTo(392f, 633f, 361f, 601.5f)
                quadTo(330f, 570f, 330f, 523f)
                quadTo(330f, 475f, 361f, 444f)
                quadTo(392f, 413f, 440f, 413f)
                quadTo(487f, 413f, 518.5f, 444f)
                quadTo(550f, 475f, 550f, 523f)
                quadTo(550f, 570f, 518.5f, 601.5f)
                quadTo(487f, 633f, 440f, 633f)
                close()
                moveTo(100f, 840f)
                quadTo(76f, 840f, 58f, 822f)
                quadTo(40f, 804f, 40f, 780f)
                lineTo(40f, 267f)
                quadTo(40f, 244f, 58f, 225.5f)
                quadTo(76f, 207f, 100f, 207f)
                lineTo(247f, 207f)
                lineTo(320f, 120f)
                lineTo(634f, 120f)
                lineTo(634f, 240f)
                lineTo(720f, 240f)
                lineTo(720f, 326f)
                lineTo(840f, 326f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 821.5f, 822f)
                quadTo(803f, 840f, 780f, 840f)
                lineTo(100f, 840f)
                close()
            }
        }.build()
        return _AddAPhoto!!
    }

@Suppress("ObjectPropertyName")
private var _AddAPhoto: ImageVector? = null

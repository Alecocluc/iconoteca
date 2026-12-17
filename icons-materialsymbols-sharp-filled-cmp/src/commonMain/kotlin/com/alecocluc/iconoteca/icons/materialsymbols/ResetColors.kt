package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ResetColors: ImageVector
    get() {
        if (_ResetColors != null) {
            return _ResetColors!!
        }
        _ResetColors = ImageVector.Builder(
            name = "ResetColors",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(705f, 940f)
                lineTo(470f, 704f)
                lineTo(663f, 511f)
                lineTo(583f, 432f)
                lineTo(625f, 389f)
                lineTo(941f, 704f)
                lineTo(705f, 940f)
                close()
                moveTo(559f, 699f)
                lineTo(850f, 699f)
                lineTo(705f, 554f)
                lineTo(559f, 699f)
                close()
                moveTo(160f, 840f)
                lineTo(160f, 780f)
                lineTo(281f, 780f)
                quadTo(208f, 732f, 164f, 653f)
                quadTo(120f, 574f, 120f, 480f)
                quadTo(120f, 405f, 148.5f, 339.5f)
                quadTo(177f, 274f, 225.5f, 225.5f)
                quadTo(274f, 177f, 339.5f, 148.5f)
                quadTo(405f, 120f, 480f, 120f)
                quadTo(614f, 120f, 713.5f, 206f)
                quadTo(813f, 292f, 835f, 420f)
                lineTo(773f, 420f)
                quadTo(750f, 318f, 669f, 249f)
                quadTo(588f, 180f, 480f, 180f)
                quadTo(355f, 180f, 267.5f, 267.5f)
                quadTo(180f, 355f, 180f, 480f)
                quadTo(180f, 561f, 218.5f, 627.5f)
                quadTo(257f, 694f, 320f, 734f)
                lineTo(320f, 620f)
                lineTo(380f, 620f)
                lineTo(380f, 840f)
                lineTo(160f, 840f)
                close()
            }
        }.build()
        return _ResetColors!!
    }

@Suppress("ObjectPropertyName")
private var _ResetColors: ImageVector? = null

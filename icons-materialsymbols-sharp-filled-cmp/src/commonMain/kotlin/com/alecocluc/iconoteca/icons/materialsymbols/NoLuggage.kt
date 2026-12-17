package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.NoLuggage: ImageVector
    get() {
        if (_NoLuggage != null) {
            return _NoLuggage!!
        }
        _NoLuggage = ImageVector.Builder(
            name = "NoLuggage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 880f)
                lineTo(260f, 840f)
                lineTo(200f, 840f)
                lineTo(200f, 286f)
                lineTo(26f, 112f)
                lineTo(69f, 69f)
                lineTo(876f, 876f)
                lineTo(833f, 919f)
                lineTo(739f, 825f)
                lineTo(739f, 840f)
                lineTo(700f, 840f)
                lineTo(700f, 880f)
                lineTo(620f, 880f)
                lineTo(620f, 840f)
                lineTo(340f, 840f)
                lineTo(340f, 880f)
                lineTo(260f, 880f)
                close()
                moveTo(365f, 720f)
                lineTo(425f, 720f)
                lineTo(425f, 511f)
                lineTo(365f, 451f)
                lineTo(365f, 720f)
                close()
                moveTo(535f, 720f)
                lineTo(595f, 720f)
                lineTo(595f, 681f)
                lineTo(535f, 621f)
                lineTo(535f, 720f)
                close()
                moveTo(760f, 674f)
                lineTo(595f, 509f)
                lineTo(595f, 360f)
                lineTo(535f, 360f)
                lineTo(535f, 449f)
                lineTo(365f, 279f)
                lineTo(365f, 80f)
                lineTo(595f, 80f)
                lineTo(595f, 240f)
                lineTo(760f, 240f)
                lineTo(760f, 674f)
                close()
                moveTo(425f, 240f)
                lineTo(535f, 240f)
                lineTo(535f, 140f)
                lineTo(425f, 140f)
                lineTo(425f, 240f)
                close()
            }
        }.build()
        return _NoLuggage!!
    }

@Suppress("ObjectPropertyName")
private var _NoLuggage: ImageVector? = null

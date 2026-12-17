package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.WatchAlert: ImageVector
    get() {
        if (_WatchAlert != null) {
            return _WatchAlert!!
        }
        _WatchAlert = ImageVector.Builder(
            name = "WatchAlert",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(366f, 880f)
                lineTo(319f, 709f)
                quadTo(264f, 674f, 232f, 614f)
                quadTo(200f, 554f, 200f, 480f)
                quadTo(200f, 406f, 232f, 345.5f)
                quadTo(264f, 285f, 319f, 251f)
                lineTo(366f, 80f)
                lineTo(594f, 80f)
                lineTo(641f, 251f)
                quadTo(696f, 285f, 728f, 345.5f)
                quadTo(760f, 406f, 760f, 480f)
                quadTo(760f, 554f, 728f, 614f)
                quadTo(696f, 674f, 641f, 709f)
                lineTo(594f, 880f)
                lineTo(366f, 880f)
                close()
                moveTo(636f, 636f)
                quadTo(700f, 572f, 700f, 480f)
                quadTo(700f, 388f, 636f, 324f)
                quadTo(572f, 260f, 480f, 260f)
                quadTo(388f, 260f, 324f, 324f)
                quadTo(260f, 388f, 260f, 480f)
                quadTo(260f, 572f, 324f, 636f)
                quadTo(388f, 700f, 480f, 700f)
                quadTo(572f, 700f, 636f, 636f)
                close()
                moveTo(503.5f, 610.5f)
                quadTo(513f, 601f, 513f, 587f)
                quadTo(513f, 573f, 503.5f, 563.5f)
                quadTo(494f, 554f, 480f, 554f)
                quadTo(466f, 554f, 456.5f, 563.5f)
                quadTo(447f, 573f, 447f, 587f)
                quadTo(447f, 601f, 456.5f, 610.5f)
                quadTo(466f, 620f, 480f, 620f)
                quadTo(494f, 620f, 503.5f, 610.5f)
                close()
                moveTo(453f, 504f)
                lineTo(513f, 504f)
                lineTo(513f, 334f)
                lineTo(453f, 334f)
                lineTo(453f, 504f)
                close()
            }
        }.build()
        return _WatchAlert!!
    }

@Suppress("ObjectPropertyName")
private var _WatchAlert: ImageVector? = null

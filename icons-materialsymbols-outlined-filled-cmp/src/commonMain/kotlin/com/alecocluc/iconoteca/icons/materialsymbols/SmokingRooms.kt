package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SmokingRooms: ImageVector
    get() {
        if (_SmokingRooms != null) {
            return _SmokingRooms!!
        }
        _SmokingRooms = ImageVector.Builder(
            name = "SmokingRooms",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 760f)
                lineTo(80f, 660f)
                lineTo(690f, 660f)
                lineTo(690f, 760f)
                lineTo(80f, 760f)
                close()
                moveTo(735f, 760f)
                lineTo(735f, 660f)
                lineTo(785f, 660f)
                lineTo(785f, 760f)
                lineTo(735f, 760f)
                close()
                moveTo(830f, 760f)
                lineTo(830f, 660f)
                lineTo(880f, 660f)
                lineTo(880f, 760f)
                lineTo(830f, 760f)
                close()
                moveTo(735f, 615f)
                lineTo(735f, 559f)
                quadTo(735f, 517f, 710.5f, 493f)
                quadTo(686f, 469f, 651f, 469f)
                lineTo(580f, 469f)
                quadTo(526f, 469f, 489.5f, 427.5f)
                quadTo(453f, 386f, 453f, 332f)
                quadTo(453f, 278f, 489.5f, 241.5f)
                quadTo(526f, 205f, 580f, 205f)
                lineTo(580f, 255f)
                quadTo(545f, 255f, 524f, 276f)
                quadTo(503f, 297f, 503f, 332f)
                quadTo(503f, 367f, 524f, 393f)
                quadTo(545f, 419f, 580f, 419f)
                lineTo(651f, 419f)
                quadTo(705f, 419f, 745f, 456f)
                quadTo(785f, 493f, 785f, 547f)
                lineTo(785f, 615f)
                lineTo(735f, 615f)
                close()
                moveTo(830f, 615f)
                lineTo(830f, 515f)
                quadTo(830f, 440f, 780f, 392f)
                quadTo(730f, 344f, 655f, 344f)
                lineTo(655f, 294f)
                quadTo(689f, 294f, 710.5f, 270f)
                quadTo(732f, 246f, 732f, 212f)
                quadTo(732f, 178f, 710.5f, 154f)
                quadTo(689f, 130f, 655f, 130f)
                lineTo(655f, 80f)
                quadTo(709f, 80f, 745.5f, 119f)
                quadTo(782f, 158f, 782f, 212f)
                quadTo(782f, 245f, 769.5f, 269f)
                quadTo(757f, 293f, 737f, 310f)
                quadTo(795f, 330f, 837.5f, 385f)
                quadTo(880f, 440f, 880f, 515f)
                lineTo(880f, 615f)
                lineTo(830f, 615f)
                close()
            }
        }.build()
        return _SmokingRooms!!
    }

@Suppress("ObjectPropertyName")
private var _SmokingRooms: ImageVector? = null

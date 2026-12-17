package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.VolumeDown: ImageVector
    get() {
        if (_VolumeDown != null) {
            return _VolumeDown!!
        }
        _VolumeDown = ImageVector.Builder(
            name = "VolumeDown",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(360f, 600f)
                lineTo(230f, 600f)
                quadTo(217f, 600f, 208.5f, 591.5f)
                quadTo(200f, 583f, 200f, 570f)
                lineTo(200f, 390f)
                quadTo(200f, 377f, 208.5f, 368.5f)
                quadTo(217f, 360f, 230f, 360f)
                lineTo(360f, 360f)
                lineTo(509f, 211f)
                quadTo(523f, 197f, 541.5f, 204.5f)
                quadTo(560f, 212f, 560f, 232f)
                lineTo(560f, 728f)
                quadTo(560f, 748f, 541.5f, 755.5f)
                quadTo(523f, 763f, 509f, 749f)
                lineTo(360f, 600f)
                close()
                moveTo(740f, 480f)
                quadTo(740f, 532f, 714f, 574f)
                quadTo(688f, 616f, 641f, 638f)
                quadTo(633f, 642f, 626.5f, 637f)
                quadTo(620f, 632f, 620f, 624f)
                lineTo(620f, 335f)
                quadTo(620f, 327f, 626.5f, 322f)
                quadTo(633f, 317f, 641f, 321f)
                quadTo(688f, 343f, 714f, 386f)
                quadTo(740f, 429f, 740f, 480f)
                close()
                moveTo(500f, 312f)
                lineTo(387f, 420f)
                lineTo(260f, 420f)
                lineTo(260f, 540f)
                lineTo(387f, 540f)
                lineTo(500f, 649f)
                lineTo(500f, 312f)
                close()
                moveTo(378f, 480f)
                close()
            }
        }.build()
        return _VolumeDown!!
    }

@Suppress("ObjectPropertyName")
private var _VolumeDown: ImageVector? = null

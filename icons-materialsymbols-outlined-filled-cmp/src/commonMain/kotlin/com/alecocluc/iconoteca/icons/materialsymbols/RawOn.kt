package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.RawOn: ImageVector
    get() {
        if (_RawOn != null) {
            return _RawOn!!
        }
        _RawOn = ImageVector.Builder(
            name = "RawOn",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 600f)
                lineTo(120f, 360f)
                lineTo(264f, 360f)
                quadTo(287f, 360f, 299.5f, 372.5f)
                quadTo(312f, 385f, 312f, 408f)
                lineTo(312f, 471f)
                quadTo(312f, 491f, 300f, 501.5f)
                quadTo(288f, 512f, 271f, 514f)
                lineTo(308f, 600f)
                lineTo(258f, 600f)
                lineTo(226f, 519f)
                lineTo(168f, 519f)
                lineTo(168f, 600f)
                lineTo(120f, 600f)
                close()
                moveTo(346f, 600f)
                lineTo(412f, 360f)
                lineTo(496f, 360f)
                lineTo(566f, 600f)
                lineTo(512f, 600f)
                lineTo(494f, 539f)
                lineTo(412f, 539f)
                lineTo(397f, 600f)
                lineTo(346f, 600f)
                close()
                moveTo(636f, 600f)
                lineTo(575f, 360f)
                lineTo(624f, 360f)
                lineTo(661f, 502f)
                lineTo(695f, 360f)
                lineTo(740f, 360f)
                lineTo(777f, 502f)
                lineTo(810f, 360f)
                lineTo(860f, 360f)
                lineTo(802f, 600f)
                lineTo(752f, 600f)
                lineTo(719f, 469f)
                lineTo(682f, 600f)
                lineTo(636f, 600f)
                close()
                moveTo(426f, 491f)
                lineTo(479f, 491f)
                lineTo(461f, 424f)
                lineTo(444f, 424f)
                lineTo(426f, 491f)
                close()
                moveTo(168f, 471f)
                lineTo(264f, 471f)
                lineTo(264f, 408f)
                lineTo(168f, 408f)
                lineTo(168f, 471f)
                close()
            }
        }.build()
        return _RawOn!!
    }

@Suppress("ObjectPropertyName")
private var _RawOn: ImageVector? = null

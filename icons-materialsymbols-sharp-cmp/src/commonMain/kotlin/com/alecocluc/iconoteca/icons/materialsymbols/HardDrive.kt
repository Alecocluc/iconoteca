package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.HardDrive: ImageVector
    get() {
        if (_HardDrive != null) {
            return _HardDrive!!
        }
        _HardDrive = ImageVector.Builder(
            name = "HardDrive",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 700f)
                lineTo(820f, 700f)
                lineTo(820f, 420f)
                lineTo(140f, 420f)
                lineTo(140f, 700f)
                close()
                moveTo(715.5f, 595.5f)
                quadTo(730f, 581f, 730f, 560f)
                quadTo(730f, 539f, 715.5f, 524.5f)
                quadTo(701f, 510f, 680f, 510f)
                quadTo(659f, 510f, 644.5f, 524.5f)
                quadTo(630f, 539f, 630f, 560f)
                quadTo(630f, 581f, 644.5f, 595.5f)
                quadTo(659f, 610f, 680f, 610f)
                quadTo(701f, 610f, 715.5f, 595.5f)
                close()
                moveTo(880f, 360f)
                lineTo(795f, 360f)
                lineTo(695f, 260f)
                lineTo(265f, 260f)
                lineTo(165f, 360f)
                lineTo(80f, 360f)
                lineTo(240f, 200f)
                lineTo(720f, 200f)
                lineTo(880f, 360f)
                close()
                moveTo(80f, 760f)
                lineTo(80f, 360f)
                lineTo(880f, 360f)
                lineTo(880f, 760f)
                lineTo(80f, 760f)
                close()
            }
        }.build()
        return _HardDrive!!
    }

@Suppress("ObjectPropertyName")
private var _HardDrive: ImageVector? = null

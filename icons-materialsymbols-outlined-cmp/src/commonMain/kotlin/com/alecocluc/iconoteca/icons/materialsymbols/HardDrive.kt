package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.HardDrive: ImageVector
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
                moveTo(715.5f, 595.38f)
                quadTo(730f, 580.76f, 730f, 559.88f)
                quadTo(730f, 539f, 715.38f, 524.5f)
                quadTo(700.76f, 510f, 679.88f, 510f)
                quadTo(659f, 510f, 644.5f, 524.62f)
                quadTo(630f, 539.24f, 630f, 560.12f)
                quadTo(630f, 581f, 644.62f, 595.5f)
                quadTo(659.24f, 610f, 680.12f, 610f)
                quadTo(701f, 610f, 715.5f, 595.38f)
                close()
                moveTo(880f, 360f)
                lineTo(795f, 360f)
                lineTo(695f, 260f)
                lineTo(265f, 260f)
                lineTo(165f, 360f)
                lineTo(80f, 360f)
                lineTo(222f, 218f)
                quadTo(230f, 210f, 241.28f, 205f)
                quadTo(252.56f, 200f, 265f, 200f)
                lineTo(695f, 200f)
                quadTo(707.44f, 200f, 718.72f, 205f)
                quadTo(730f, 210f, 738f, 218f)
                lineTo(880f, 360f)
                close()
                moveTo(140f, 760f)
                quadTo(115.25f, 760f, 97.63f, 742.37f)
                quadTo(80f, 724.75f, 80f, 700f)
                lineTo(80f, 360f)
                lineTo(880f, 360f)
                lineTo(880f, 700f)
                quadTo(880f, 724.75f, 862.38f, 742.37f)
                quadTo(844.75f, 760f, 820f, 760f)
                lineTo(140f, 760f)
                close()
            }
        }.build()
        return _HardDrive!!
    }

@Suppress("ObjectPropertyName")
private var _HardDrive: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HardDrive: ImageVector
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
                moveTo(680f, 630f)
                quadTo(700f, 630f, 715f, 615.5f)
                quadTo(730f, 601f, 730f, 580f)
                quadTo(730f, 560f, 715f, 545f)
                quadTo(700f, 530f, 680f, 530f)
                quadTo(659f, 530f, 644.5f, 545f)
                quadTo(630f, 560f, 630f, 580f)
                quadTo(630f, 601f, 644.5f, 615.5f)
                quadTo(659f, 630f, 680f, 630f)
                close()
                moveTo(80f, 390f)
                lineTo(222f, 218f)
                quadTo(230f, 209f, 241f, 204.5f)
                quadTo(252f, 200f, 264f, 200f)
                lineTo(695f, 200f)
                quadTo(707f, 200f, 718f, 204.5f)
                quadTo(729f, 209f, 737f, 218f)
                lineTo(880f, 390f)
                lineTo(80f, 390f)
                close()
                moveTo(140f, 760f)
                quadTo(114f, 760f, 97f, 743f)
                quadTo(80f, 726f, 80f, 700f)
                lineTo(80f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 700f)
                quadTo(880f, 726f, 862.5f, 743f)
                quadTo(845f, 760f, 820f, 760f)
                lineTo(140f, 760f)
                close()
            }
        }.build()
        return _HardDrive!!
    }

@Suppress("ObjectPropertyName")
private var _HardDrive: ImageVector? = null

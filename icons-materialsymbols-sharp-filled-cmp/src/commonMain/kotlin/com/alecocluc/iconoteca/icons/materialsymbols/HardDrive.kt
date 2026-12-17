package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.HardDrive: ImageVector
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
                moveTo(715.5f, 615.5f)
                quadTo(730f, 601f, 730f, 580f)
                quadTo(730f, 559f, 715.5f, 544.5f)
                quadTo(701f, 530f, 680f, 530f)
                quadTo(659f, 530f, 644.5f, 544.5f)
                quadTo(630f, 559f, 630f, 580f)
                quadTo(630f, 601f, 644.5f, 615.5f)
                quadTo(659f, 630f, 680f, 630f)
                quadTo(701f, 630f, 715.5f, 615.5f)
                close()
                moveTo(880f, 390f)
                lineTo(80f, 390f)
                lineTo(237f, 200f)
                lineTo(723f, 200f)
                lineTo(880f, 390f)
                close()
                moveTo(80f, 760f)
                lineTo(80f, 450f)
                lineTo(880f, 450f)
                lineTo(880f, 760f)
                lineTo(80f, 760f)
                close()
            }
        }.build()
        return _HardDrive!!
    }

@Suppress("ObjectPropertyName")
private var _HardDrive: ImageVector? = null

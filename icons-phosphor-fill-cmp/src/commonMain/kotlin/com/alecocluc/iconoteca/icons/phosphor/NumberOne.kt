package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.NumberOne: ImageVector
    get() {
        if (_NumberOne != null) {
            return _NumberOne!!
        }
        _NumberOne = ImageVector.Builder(
            name = "NumberOne",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 24f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 200f, 24f)
                close()
                moveTo(144f, 184f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(84.94f)
                lineTo(107.58f, 95.16f)
                arcToRelative(8f, 8f, 0f, true, true, -7.16f, -14.32f)
                lineToRelative(32f, -16f)
                arcTo(8f, 8f, 0f, false, true, 144f, 72f)
                close()
            }
        }.build()
        return _NumberOne!!
    }

@Suppress("ObjectPropertyName")
private var _NumberOne: ImageVector? = null

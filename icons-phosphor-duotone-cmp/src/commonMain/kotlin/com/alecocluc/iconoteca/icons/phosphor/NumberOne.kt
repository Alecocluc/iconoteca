package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.NumberOne: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 40f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, true, 56f, 24f)
                horizontalLineTo(200f)
                arcTo(16f, 16f, 0f, false, true, 216f, 40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 48f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(62.13f)
                lineTo(100.12f, 78.86f)
                arcToRelative(8f, 8f, 0f, true, true, -8.24f, -13.72f)
                lineToRelative(40f, -24f)
                arcTo(8f, 8f, 0f, false, true, 144f, 48f)
                close()
            }
        }.build()
        return _NumberOne!!
    }

@Suppress("ObjectPropertyName")
private var _NumberOne: ImageVector? = null

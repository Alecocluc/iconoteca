package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.NumberFive: ImageVector
    get() {
        if (_NumberFive != null) {
            return _NumberFive!!
        }
        _NumberFive = ImageVector.Builder(
            name = "NumberFive",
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
                moveTo(176f, 160f)
                arcToRelative(56f, 56f, 0f, false, true, -93.33f, 41.74f)
                arcToRelative(8f, 8f, 0f, true, true, 10.66f, -11.92f)
                arcToRelative(40f, 40f, 0f, true, false, 0.77f, -60.3f)
                arcToRelative(8f, 8f, 0f, false, true, -13f, -7.66f)
                lineTo(96.16f, 46.43f)
                arcTo(8f, 8f, 0f, false, true, 104f, 40f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(110.56f)
                lineToRelative(-10.32f, 51.6f)
                arcTo(56f, 56f, 0f, false, true, 176f, 160f)
                close()
            }
        }.build()
        return _NumberFive!!
    }

@Suppress("ObjectPropertyName")
private var _NumberFive: ImageVector? = null

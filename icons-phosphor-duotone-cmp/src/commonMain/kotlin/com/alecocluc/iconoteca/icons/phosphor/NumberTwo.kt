package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.NumberTwo: ImageVector
    get() {
        if (_NumberTwo != null) {
            return _NumberTwo!!
        }
        _NumberTwo = ImageVector.Builder(
            name = "NumberTwo",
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
                moveTo(176f, 208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, -6.4f, -12.8f)
                lineToRelative(71.94f, -95.92f)
                arcToRelative(32f, 32f, 0f, true, false, -51.1f, -38.53f)
                arcToRelative(32.5f, 32.5f, 0f, false, false, -3.78f, 6.46f)
                arcTo(8f, 8f, 0f, true, true, 84f, 68.8f)
                arcToRelative(48f, 48f, 0f, true, true, 82.33f, 48.09f)
                lineTo(104f, 200f)
                horizontalLineToRelative(64f)
                arcTo(8f, 8f, 0f, false, true, 176f, 208f)
                close()
            }
        }.build()
        return _NumberTwo!!
    }

@Suppress("ObjectPropertyName")
private var _NumberTwo: ImageVector? = null

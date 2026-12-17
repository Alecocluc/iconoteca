package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.NumberFour: ImageVector
    get() {
        if (_NumberFour != null) {
            return _NumberFour!!
        }
        _NumberFour = ImageVector.Builder(
            name = "NumberFour",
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
                moveTo(184f, 152f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(160f)
                verticalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(160f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, -7.53f, -10.69f)
                lineToRelative(40f, -112f)
                arcToRelative(8f, 8f, 0f, false, true, 15.06f, 5.38f)
                lineTo(83.35f, 144f)
                horizontalLineTo(144f)
                verticalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(48f)
                horizontalLineToRelative(16f)
                arcTo(8f, 8f, 0f, false, true, 184f, 152f)
                close()
            }
        }.build()
        return _NumberFour!!
    }

@Suppress("ObjectPropertyName")
private var _NumberFour: ImageVector? = null

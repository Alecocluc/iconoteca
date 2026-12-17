package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.MagnetStraight: ImageVector
    get() {
        if (_MagnetStraight != null) {
            return _MagnetStraight!!
        }
        _MagnetStraight = ImageVector.Builder(
            name = "MagnetStraight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(104f, 56f)
                verticalLineTo(96f)
                horizontalLineTo(48f)
                verticalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(96f)
                arcTo(8f, 8f, 0f, false, true, 104f, 56f)
                close()
                moveToRelative(96f, -8f)
                horizontalLineTo(160f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(96f)
                horizontalLineToRelative(56f)
                verticalLineTo(56f)
                arcTo(8f, 8f, 0f, false, false, 200f, 48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 40f)
                horizontalLineTo(160f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(88f)
                arcToRelative(16f, 16f, 0f, false, true, -32f, 0f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 96f, 40f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 56f)
                verticalLineToRelative(88f)
                arcToRelative(88f, 88f, 0f, false, false, 88f, 88f)
                horizontalLineToRelative(0.67f)
                curveToRelative(48.15f, -0.36f, 87.33f, -40.29f, 87.33f, -89f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 200f, 40f)
                close()
                moveToRelative(0f, 16f)
                verticalLineTo(88f)
                horizontalLineTo(160f)
                verticalLineTo(56f)
                close()
                moveTo(96f, 56f)
                verticalLineTo(88f)
                horizontalLineTo(56f)
                verticalLineTo(56f)
                close()
                moveToRelative(32.55f, 160f)
                arcTo(72f, 72f, 0f, false, true, 56f, 144f)
                verticalLineTo(104f)
                horizontalLineTo(96f)
                verticalLineToRelative(40f)
                arcToRelative(32f, 32f, 0f, false, false, 64f, 0f)
                verticalLineTo(104f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(39f)
                curveTo(200f, 183f, 168f, 215.71f, 128.55f, 216f)
                close()
            }
        }.build()
        return _MagnetStraight!!
    }

@Suppress("ObjectPropertyName")
private var _MagnetStraight: ImageVector? = null

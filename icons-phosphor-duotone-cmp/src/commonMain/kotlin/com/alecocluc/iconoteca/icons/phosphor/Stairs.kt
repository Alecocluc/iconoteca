package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Stairs: ImageVector
    get() {
        if (_Stairs != null) {
            return _Stairs!!
        }
        _Stairs = ImageVector.Builder(
            name = "Stairs",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 40f)
                verticalLineTo(96f)
                horizontalLineTo(152f)
                verticalLineToRelative(40f)
                horizontalLineTo(104f)
                verticalLineToRelative(40f)
                horizontalLineTo(48f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(200f)
                arcTo(8f, 8f, 0f, false, true, 208f, 40f)
                close()
            }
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
                moveTo(152f, 144f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(24f)
                horizontalLineTo(112f)
                verticalLineTo(144f)
                close()
                moveToRelative(8f, -16f)
                verticalLineTo(104f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(24f)
                close()
                moveToRelative(40f, -88f)
                verticalLineTo(88f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(32f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(32f)
                horizontalLineTo(56f)
                verticalLineTo(40f)
                close()
                moveToRelative(0f, 176f)
                horizontalLineTo(56f)
                verticalLineTo(184f)
                horizontalLineTo(200f)
                verticalLineToRelative(32f)
                close()
            }
        }.build()
        return _Stairs!!
    }

@Suppress("ObjectPropertyName")
private var _Stairs: ImageVector? = null

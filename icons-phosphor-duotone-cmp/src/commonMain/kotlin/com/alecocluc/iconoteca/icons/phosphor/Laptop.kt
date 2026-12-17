package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Laptop: ImageVector
    get() {
        if (_Laptop != null) {
            return _Laptop!!
        }
        _Laptop = ImageVector.Builder(
            name = "Laptop",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 72f)
                verticalLineTo(176f)
                horizontalLineTo(40f)
                verticalLineTo(72f)
                arcTo(16f, 16f, 0f, false, true, 56f, 56f)
                horizontalLineTo(200f)
                arcTo(16f, 16f, 0f, false, true, 216f, 72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 168f)
                horizontalLineToRelative(-8f)
                verticalLineTo(72f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, -24f)
                horizontalLineTo(56f)
                arcTo(24f, 24f, 0f, false, false, 32f, 72f)
                verticalLineToRelative(96f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(16f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, 24f)
                horizontalLineTo(216f)
                arcToRelative(24f, 24f, 0f, false, false, 24f, -24f)
                verticalLineTo(176f)
                arcTo(8f, 8f, 0f, false, false, 232f, 168f)
                close()
                moveTo(48f, 72f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(96f)
                horizontalLineTo(48f)
                close()
                moveTo(224f, 192f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineToRelative(-8f)
                horizontalLineTo(224f)
                close()
                moveTo(152f, 88f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(32f)
                arcTo(8f, 8f, 0f, false, true, 152f, 88f)
                close()
            }
        }.build()
        return _Laptop!!
    }

@Suppress("ObjectPropertyName")
private var _Laptop: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Backpack: ImageVector
    get() {
        if (_Backpack != null) {
            return _Backpack!!
        }
        _Backpack = ImageVector.Builder(
            name = "Backpack",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 96f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(176f)
                verticalLineTo(152f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(96f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, 16f)
                verticalLineToRelative(72f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(96f)
                arcTo(48f, 48f, 0f, false, true, 96f, 48f)
                horizontalLineToRelative(64f)
                arcTo(48f, 48f, 0f, false, true, 208f, 96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168f, 40.58f)
                verticalLineTo(32f)
                arcTo(24f, 24f, 0f, false, false, 144f, 8f)
                horizontalLineTo(112f)
                arcTo(24f, 24f, 0f, false, false, 88f, 32f)
                verticalLineToRelative(8.58f)
                arcTo(56.09f, 56.09f, 0f, false, false, 40f, 96f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(96f)
                arcTo(56.09f, 56.09f, 0f, false, false, 168f, 40.58f)
                close()
                moveTo(112f, 24f)
                horizontalLineToRelative(32f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(8f)
                horizontalLineTo(104f)
                verticalLineTo(32f)
                arcTo(8f, 8f, 0f, false, true, 112f, 24f)
                close()
                moveToRelative(56f, 136f)
                horizontalLineTo(88f)
                verticalLineToRelative(-8f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                close()
                moveTo(88f, 176f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(16f)
                verticalLineToRelative(40f)
                horizontalLineTo(88f)
                close()
                moveToRelative(112f, 40f)
                horizontalLineTo(184f)
                verticalLineTo(152f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, -24f)
                horizontalLineTo(96f)
                arcToRelative(24f, 24f, 0f, false, false, -24f, 24f)
                verticalLineToRelative(64f)
                horizontalLineTo(56f)
                verticalLineTo(96f)
                arcTo(40f, 40f, 0f, false, true, 96f, 56f)
                horizontalLineToRelative(64f)
                arcToRelative(40f, 40f, 0f, false, true, 40f, 40f)
                verticalLineTo(216f)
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
        return _Backpack!!
    }

@Suppress("ObjectPropertyName")
private var _Backpack: ImageVector? = null

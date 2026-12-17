package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Keyboard: ImageVector
    get() {
        if (_Keyboard != null) {
            return _Keyboard!!
        }
        _Keyboard = ImageVector.Builder(
            name = "Keyboard",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(232f, 64.49f)
                verticalLineToRelative(127f)
                arcToRelative(8.49f, 8.49f, 0f, false, true, -8.49f, 8.49f)
                horizontalLineToRelative(-191f)
                arcTo(8.49f, 8.49f, 0f, false, true, 24f, 191.51f)
                verticalLineToRelative(-127f)
                arcTo(8.49f, 8.49f, 0f, false, true, 32.49f, 56f)
                horizontalLineToRelative(191f)
                arcTo(8.49f, 8.49f, 0f, false, true, 232f, 64.49f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(223.51f, 48f)
                horizontalLineToRelative(-191f)
                arcTo(16.51f, 16.51f, 0f, false, false, 16f, 64.49f)
                verticalLineToRelative(127f)
                arcTo(16.51f, 16.51f, 0f, false, false, 32.49f, 208f)
                horizontalLineToRelative(191f)
                arcTo(16.51f, 16.51f, 0f, false, false, 240f, 191.51f)
                verticalLineToRelative(-127f)
                arcTo(16.51f, 16.51f, 0f, false, false, 223.51f, 48f)
                close()
                moveTo(224f, 191.51f)
                arcToRelative(0.49f, 0.49f, 0f, false, true, -0.49f, 0.49f)
                horizontalLineToRelative(-191f)
                arcToRelative(0.49f, 0.49f, 0f, false, true, -0.49f, -0.49f)
                verticalLineToRelative(-127f)
                arcToRelative(0.49f, 0.49f, 0f, false, true, 0.49f, -0.49f)
                horizontalLineToRelative(191f)
                arcToRelative(0.49f, 0.49f, 0f, false, true, 0.49f, 0.49f)
                close()
                moveTo(208f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(200f)
                arcTo(8f, 8f, 0f, false, true, 208f, 128f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(200f)
                arcTo(8f, 8f, 0f, false, true, 208f, 96f)
                close()
                moveTo(72f, 160f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(8f)
                arcTo(8f, 8f, 0f, false, true, 72f, 160f)
                close()
                moveToRelative(96f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(64f)
                arcTo(8f, 8f, 0f, false, true, 168f, 160f)
                close()
                moveToRelative(40f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineToRelative(-8f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(8f)
                arcTo(8f, 8f, 0f, false, true, 208f, 160f)
                close()
            }
        }.build()
        return _Keyboard!!
    }

@Suppress("ObjectPropertyName")
private var _Keyboard: ImageVector? = null

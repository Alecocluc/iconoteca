package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Keyboard: ImageVector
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
            ) {
                moveTo(223.51f, 50f)
                horizontalLineToRelative(-191f)
                arcTo(14.51f, 14.51f, 0f, false, false, 18f, 64.49f)
                verticalLineToRelative(127f)
                arcTo(14.51f, 14.51f, 0f, false, false, 32.49f, 206f)
                horizontalLineToRelative(191f)
                arcTo(14.51f, 14.51f, 0f, false, false, 238f, 191.51f)
                verticalLineToRelative(-127f)
                arcTo(14.51f, 14.51f, 0f, false, false, 223.51f, 50f)
                close()
                moveTo(226f, 191.51f)
                arcToRelative(2.49f, 2.49f, 0f, false, true, -2.49f, 2.49f)
                horizontalLineToRelative(-191f)
                arcTo(2.49f, 2.49f, 0f, false, true, 30f, 191.51f)
                verticalLineToRelative(-127f)
                arcTo(2.49f, 2.49f, 0f, false, true, 32.49f, 62f)
                horizontalLineToRelative(191f)
                arcTo(2.49f, 2.49f, 0f, false, true, 226f, 64.49f)
                close()
                moveTo(206f, 128f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(200f)
                arcTo(6f, 6f, 0f, false, true, 206f, 128f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(200f)
                arcTo(6f, 6f, 0f, false, true, 206f, 96f)
                close()
                moveTo(70f, 160f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(8f)
                arcTo(6f, 6f, 0f, false, true, 70f, 160f)
                close()
                moveToRelative(96f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(64f)
                arcTo(6f, 6f, 0f, false, true, 166f, 160f)
                close()
                moveToRelative(40f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineToRelative(-8f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(8f)
                arcTo(6f, 6f, 0f, false, true, 206f, 160f)
                close()
            }
        }.build()
        return _Keyboard!!
    }

@Suppress("ObjectPropertyName")
private var _Keyboard: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Keyboard: ImageVector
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
                moveTo(223.51f, 52f)
                horizontalLineToRelative(-191f)
                arcTo(12.5f, 12.5f, 0f, false, false, 20f, 64.49f)
                verticalLineToRelative(127f)
                arcTo(12.5f, 12.5f, 0f, false, false, 32.49f, 204f)
                horizontalLineToRelative(191f)
                arcTo(12.5f, 12.5f, 0f, false, false, 236f, 191.51f)
                verticalLineToRelative(-127f)
                arcTo(12.5f, 12.5f, 0f, false, false, 223.51f, 52f)
                close()
                moveTo(228f, 191.51f)
                arcToRelative(4.49f, 4.49f, 0f, false, true, -4.49f, 4.49f)
                horizontalLineToRelative(-191f)
                arcTo(4.49f, 4.49f, 0f, false, true, 28f, 191.51f)
                verticalLineToRelative(-127f)
                arcTo(4.49f, 4.49f, 0f, false, true, 32.49f, 60f)
                horizontalLineToRelative(191f)
                arcTo(4.49f, 4.49f, 0f, false, true, 228f, 64.49f)
                close()
                moveTo(204f, 128f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(200f)
                arcTo(4f, 4f, 0f, false, true, 204f, 128f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(200f)
                arcTo(4f, 4f, 0f, false, true, 204f, 96f)
                close()
                moveTo(68f, 160f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(8f)
                arcTo(4f, 4f, 0f, false, true, 68f, 160f)
                close()
                moveToRelative(96f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(64f)
                arcTo(4f, 4f, 0f, false, true, 164f, 160f)
                close()
                moveToRelative(40f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineToRelative(-8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(8f)
                arcTo(4f, 4f, 0f, false, true, 204f, 160f)
                close()
            }
        }.build()
        return _Keyboard!!
    }

@Suppress("ObjectPropertyName")
private var _Keyboard: ImageVector? = null

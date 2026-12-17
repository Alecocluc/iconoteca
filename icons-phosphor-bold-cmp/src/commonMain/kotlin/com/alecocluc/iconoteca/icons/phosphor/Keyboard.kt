package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Keyboard: ImageVector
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
                moveTo(223.51f, 44f)
                horizontalLineToRelative(-191f)
                arcTo(20.51f, 20.51f, 0f, false, false, 12f, 64.49f)
                verticalLineToRelative(127f)
                arcTo(20.51f, 20.51f, 0f, false, false, 32.49f, 212f)
                horizontalLineToRelative(191f)
                arcTo(20.51f, 20.51f, 0f, false, false, 244f, 191.51f)
                verticalLineToRelative(-127f)
                arcTo(20.51f, 20.51f, 0f, false, false, 223.51f, 44f)
                close()
                moveTo(220f, 188f)
                horizontalLineTo(36f)
                verticalLineTo(68f)
                horizontalLineTo(220f)
                close()
                moveTo(52f, 128f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(64f)
                arcTo(12f, 12f, 0f, false, true, 52f, 128f)
                close()
                moveToRelative(0f, -36f)
                arcTo(12f, 12f, 0f, false, true, 64f, 80f)
                horizontalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(64f)
                arcTo(12f, 12f, 0f, false, true, 52f, 92f)
                close()
                moveToRelative(0f, 72f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(64f)
                arcTo(12f, 12f, 0f, false, true, 52f, 164f)
                close()
                moveToRelative(108f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(108f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(40f)
                arcTo(12f, 12f, 0f, false, true, 160f, 164f)
                close()
                moveToRelative(44f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineToRelative(-8f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(8f)
                arcTo(12f, 12f, 0f, false, true, 204f, 164f)
                close()
            }
        }.build()
        return _Keyboard!!
    }

@Suppress("ObjectPropertyName")
private var _Keyboard: ImageVector? = null

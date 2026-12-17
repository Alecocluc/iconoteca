package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.AddressBook: ImageVector
    get() {
        if (_AddressBook != null) {
            return _AddressBook!!
        }
        _AddressBook = ImageVector.Builder(
            name = "AddressBook",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(154.7f, 142.75f)
                arcToRelative(36f, 36f, 0f, true, false, -37.4f, 0f)
                arcTo(63.61f, 63.61f, 0f, false, false, 84.8f, 165.6f)
                arcToRelative(4f, 4f, 0f, false, false, 6.4f, 4.8f)
                arcToRelative(56f, 56f, 0f, false, true, 89.6f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, 6.4f, -4.8f)
                arcTo(63.65f, 63.65f, 0f, false, false, 154.7f, 142.75f)
                close()
                moveTo(108f, 112f)
                arcToRelative(28f, 28f, 0f, true, true, 28f, 28f)
                arcTo(28f, 28f, 0f, false, true, 108f, 112f)
                close()
                moveTo(208f, 28f)
                horizontalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 52f, 40f)
                verticalLineTo(68f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(52f)
                verticalLineToRelative(48f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(52f)
                verticalLineToRelative(48f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(52f)
                verticalLineToRelative(28f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 208f, 28f)
                close()
                moveToRelative(4f, 188f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _AddressBook!!
    }

@Suppress("ObjectPropertyName")
private var _AddressBook: ImageVector? = null

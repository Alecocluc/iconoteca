package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.AddressBook: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 32f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(40f)
                arcTo(8f, 8f, 0f, false, false, 208f, 32f)
                close()
                moveTo(136f, 144f)
                arcToRelative(32f, 32f, 0f, true, true, 32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 136f, 144f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(83.19f, 174.4f)
                arcToRelative(8f, 8f, 0f, false, false, 11.21f, -1.6f)
                arcToRelative(52f, 52f, 0f, false, true, 83.2f, 0f)
                arcToRelative(8f, 8f, 0f, true, false, 12.8f, -9.6f)
                arcTo(67.88f, 67.88f, 0f, false, false, 163f, 141.51f)
                arcToRelative(40f, 40f, 0f, true, false, -53.94f, 0f)
                arcTo(67.88f, 67.88f, 0f, false, false, 81.6f, 163.2f)
                arcTo(8f, 8f, 0f, false, false, 83.19f, 174.4f)
                close()
                moveTo(112f, 112f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, 24f)
                arcTo(24f, 24f, 0f, false, true, 112f, 112f)
                close()
                moveToRelative(96f, -88f)
                horizontalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 48f, 40f)
                verticalLineTo(64f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(48f)
                verticalLineToRelative(40f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(48f)
                verticalLineToRelative(40f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(48f)
                verticalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 208f, 24f)
                close()
                moveToRelative(0f, 192f)
                horizontalLineTo(64f)
                verticalLineTo(40f)
                horizontalLineTo(208f)
                close()
            }
        }.build()
        return _AddressBook!!
    }

@Suppress("ObjectPropertyName")
private var _AddressBook: ImageVector? = null

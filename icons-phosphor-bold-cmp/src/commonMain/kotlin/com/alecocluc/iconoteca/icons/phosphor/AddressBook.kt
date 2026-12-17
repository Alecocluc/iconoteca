package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.AddressBook: ImageVector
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
                moveTo(208f, 20f)
                horizontalLineTo(64f)
                arcTo(20f, 20f, 0f, false, false, 44f, 40f)
                verticalLineTo(60f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(44f)
                verticalLineToRelative(32f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(44f)
                verticalLineToRelative(32f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(44f)
                verticalLineToRelative(20f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 208f, 20f)
                close()
                moveToRelative(-4f, 192f)
                horizontalLineTo(68f)
                verticalLineTo(44f)
                horizontalLineTo(204f)
                close()
                moveTo(100.8f, 171.37f)
                arcToRelative(48f, 48f, 0f, false, true, 70.4f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 17.6f, -16.32f)
                arcToRelative(72f, 72f, 0f, false, false, -19.21f, -14.68f)
                arcToRelative(44f, 44f, 0f, true, false, -67.19f, 0f)
                arcToRelative(72.12f, 72.12f, 0f, false, false, -19.2f, 14.68f)
                arcToRelative(12f, 12f, 0f, false, false, 17.6f, 16.32f)
                close()
                moveTo(116f, 112f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 116f, 112f)
                close()
            }
        }.build()
        return _AddressBook!!
    }

@Suppress("ObjectPropertyName")
private var _AddressBook: ImageVector? = null

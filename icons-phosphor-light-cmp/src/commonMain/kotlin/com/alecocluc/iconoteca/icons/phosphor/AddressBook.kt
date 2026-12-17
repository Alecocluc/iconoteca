package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.AddressBook: ImageVector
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
                moveTo(159.11f, 142.13f)
                arcToRelative(38f, 38f, 0f, true, false, -46.22f, 0f)
                arcTo(65.75f, 65.75f, 0f, false, false, 83.2f, 164.4f)
                arcToRelative(6f, 6f, 0f, false, false, 9.6f, 7.2f)
                arcToRelative(54f, 54f, 0f, false, true, 86.4f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, 9.6f, -7.2f)
                arcTo(65.75f, 65.75f, 0f, false, false, 159.11f, 142.13f)
                close()
                moveTo(110f, 112f)
                arcToRelative(26f, 26f, 0f, true, true, 26f, 26f)
                arcTo(26f, 26f, 0f, false, true, 110f, 112f)
                close()
                moveToRelative(98f, -86f)
                horizontalLineTo(64f)
                arcTo(14f, 14f, 0f, false, false, 50f, 40f)
                verticalLineTo(66f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(50f)
                verticalLineToRelative(44f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(50f)
                verticalLineToRelative(44f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(50f)
                verticalLineToRelative(26f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 208f, 26f)
                close()
                moveToRelative(2f, 190f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(64f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _AddressBook!!
    }

@Suppress("ObjectPropertyName")
private var _AddressBook: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.AddressBook: ImageVector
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
                moveTo(160f, 112f)
                arcToRelative(24f, 24f, 0f, true, true, -24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 160f, 112f)
                close()
                moveToRelative(64f, -72f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(64f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(192f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(48f)
                verticalLineTo(136f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(48f)
                verticalLineTo(80f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(48f)
                verticalLineTo(40f)
                arcTo(16f, 16f, 0f, false, true, 64f, 24f)
                horizontalLineTo(208f)
                arcTo(16f, 16f, 0f, false, true, 224f, 40f)
                close()
                moveTo(190.4f, 163.2f)
                arcTo(67.88f, 67.88f, 0f, false, false, 163f, 141.51f)
                arcToRelative(40f, 40f, 0f, true, false, -53.94f, 0f)
                arcTo(67.88f, 67.88f, 0f, false, false, 81.6f, 163.2f)
                arcToRelative(8f, 8f, 0f, true, false, 12.8f, 9.6f)
                arcToRelative(52f, 52f, 0f, false, true, 83.2f, 0f)
                arcToRelative(8f, 8f, 0f, true, false, 12.8f, -9.6f)
                close()
            }
        }.build()
        return _AddressBook!!
    }

@Suppress("ObjectPropertyName")
private var _AddressBook: ImageVector? = null

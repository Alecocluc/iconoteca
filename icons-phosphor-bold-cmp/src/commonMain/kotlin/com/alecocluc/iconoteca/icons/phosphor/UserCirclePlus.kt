package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.UserCirclePlus: ImageVector
    get() {
        if (_UserCirclePlus != null) {
            return _UserCirclePlus!!
        }
        _UserCirclePlus = ImageVector.Builder(
            name = "UserCirclePlus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164f, 56f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(12f)
                verticalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineTo(44f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(212f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(68f)
                horizontalLineTo(176f)
                arcTo(12f, 12f, 0f, false, true, 164f, 56f)
                close()
                moveToRelative(70.51f, 54f)
                arcTo(107.88f, 107.88f, 0f, true, true, 146f, 21.49f)
                arcToRelative(12f, 12f, 0f, false, true, -4f, 23.67f)
                arcTo(85f, 85f, 0f, false, false, 128f, 44f)
                arcTo(83.94f, 83.94f, 0f, false, false, 62.05f, 179.94f)
                arcToRelative(83.48f, 83.48f, 0f, false, true, 29f, -23.42f)
                arcToRelative(52f, 52f, 0f, true, true, 74f, 0f)
                arcToRelative(83.36f, 83.36f, 0f, false, true, 29f, 23.42f)
                arcTo(83.52f, 83.52f, 0f, false, false, 212f, 128f)
                arcToRelative(85.2f, 85.2f, 0f, false, false, -1.16f, -14f)
                arcToRelative(12f, 12f, 0f, false, true, 23.67f, -4f)
                close()
                moveTo(128f, 148f)
                arcToRelative(28f, 28f, 0f, true, false, -28f, -28f)
                arcTo(28f, 28f, 0f, false, false, 128f, 148f)
                close()
                moveToRelative(0f, 64f)
                arcToRelative(83.53f, 83.53f, 0f, false, false, 48.43f, -15.43f)
                arcToRelative(60f, 60f, 0f, false, false, -96.86f, 0f)
                arcTo(83.53f, 83.53f, 0f, false, false, 128f, 212f)
                close()
            }
        }.build()
        return _UserCirclePlus!!
    }

@Suppress("ObjectPropertyName")
private var _UserCirclePlus: ImageVector? = null

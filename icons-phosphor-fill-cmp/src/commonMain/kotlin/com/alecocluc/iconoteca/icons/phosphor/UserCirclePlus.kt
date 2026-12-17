package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.UserCirclePlus: ImageVector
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
                moveTo(128f, 76f)
                arcToRelative(44f, 44f, 0f, true, true, -44f, 44f)
                arcTo(44f, 44f, 0f, false, true, 128f, 76f)
                close()
                moveToRelative(48f, -12f)
                horizontalLineToRelative(16f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(64f)
                horizontalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(208f)
                verticalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(48f)
                horizontalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(45.35f, 40.11f)
                arcToRelative(8f, 8f, 0f, false, false, -6.57f, 9.21f)
                arcTo(88.85f, 88.85f, 0f, false, true, 216f, 128f)
                arcToRelative(87.62f, 87.62f, 0f, false, true, -22.24f, 58.41f)
                arcTo(79.86f, 79.86f, 0f, false, false, 172f, 165.1f)
                arcToRelative(4f, 4f, 0f, false, false, -4.84f, 0.32f)
                arcToRelative(59.81f, 59.81f, 0f, false, true, -78.27f, 0f)
                arcTo(4f, 4f, 0f, false, false, 84f, 165.1f)
                arcToRelative(79.71f, 79.71f, 0f, false, false, -21.79f, 21.31f)
                arcTo(88f, 88f, 0f, false, true, 128f, 40f)
                arcToRelative(88.76f, 88.76f, 0f, false, true, 14.68f, 1.22f)
                arcToRelative(8f, 8f, 0f, false, false, 2.64f, -15.78f)
                arcToRelative(103.92f, 103.92f, 0f, true, false, 85.24f, 85.24f)
                arcTo(8f, 8f, 0f, false, false, 221.35f, 104.11f)
                close()
            }
        }.build()
        return _UserCirclePlus!!
    }

@Suppress("ObjectPropertyName")
private var _UserCirclePlus: ImageVector? = null

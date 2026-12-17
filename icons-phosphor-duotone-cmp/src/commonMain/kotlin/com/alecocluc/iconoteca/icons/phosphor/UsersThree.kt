package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.UsersThree: ImageVector
    get() {
        if (_UsersThree != null) {
            return _UsersThree!!
        }
        _UsersThree = ImageVector.Builder(
            name = "UsersThree",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(168f, 144f)
                arcToRelative(40f, 40f, 0f, true, true, -40f, -40f)
                arcTo(40f, 40f, 0f, false, true, 168f, 144f)
                close()
                moveTo(64f, 56f)
                arcTo(32f, 32f, 0f, true, false, 96f, 88f)
                arcTo(32f, 32f, 0f, false, false, 64f, 56f)
                close()
                moveToRelative(128f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 32f, 32f)
                arcTo(32f, 32f, 0f, false, false, 192f, 56f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244.8f, 150.4f)
                arcToRelative(8f, 8f, 0f, false, true, -11.2f, -1.6f)
                arcTo(51.6f, 51.6f, 0f, false, false, 192f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                arcToRelative(24f, 24f, 0f, true, false, -23.24f, -30f)
                arcToRelative(8f, 8f, 0f, true, true, -15.5f, -4f)
                arcTo(40f, 40f, 0f, true, true, 219f, 117.51f)
                arcToRelative(67.94f, 67.94f, 0f, false, true, 27.43f, 21.68f)
                arcTo(8f, 8f, 0f, false, true, 244.8f, 150.4f)
                close()
                moveTo(190.92f, 212f)
                arcToRelative(8f, 8f, 0f, true, true, -13.85f, 8f)
                arcToRelative(57f, 57f, 0f, false, false, -98.15f, 0f)
                arcToRelative(8f, 8f, 0f, true, true, -13.84f, -8f)
                arcToRelative(72.06f, 72.06f, 0f, false, true, 33.74f, -29.92f)
                arcToRelative(48f, 48f, 0f, true, true, 58.36f, 0f)
                arcTo(72.06f, 72.06f, 0f, false, true, 190.92f, 212f)
                close()
                moveTo(128f, 176f)
                arcToRelative(32f, 32f, 0f, true, false, -32f, -32f)
                arcTo(32f, 32f, 0f, false, false, 128f, 176f)
                close()
                moveTo(72f, 120f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                arcTo(24f, 24f, 0f, true, true, 87.24f, 82f)
                arcToRelative(8f, 8f, 0f, true, false, 15.5f, -4f)
                arcTo(40f, 40f, 0f, true, false, 37f, 117.51f)
                arcTo(67.94f, 67.94f, 0f, false, false, 9.6f, 139.19f)
                arcToRelative(8f, 8f, 0f, true, false, 12.8f, 9.61f)
                arcTo(51.6f, 51.6f, 0f, false, true, 64f, 128f)
                arcTo(8f, 8f, 0f, false, false, 72f, 120f)
                close()
            }
        }.build()
        return _UsersThree!!
    }

@Suppress("ObjectPropertyName")
private var _UsersThree: ImageVector? = null

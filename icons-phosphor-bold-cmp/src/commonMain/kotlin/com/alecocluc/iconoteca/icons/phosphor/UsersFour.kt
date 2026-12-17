package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.UsersFour: ImageVector
    get() {
        if (_UsersFour != null) {
            return _UsersFour!!
        }
        _UsersFour = ImageVector.Builder(
            name = "UsersFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.79f, 121.59f)
                arcToRelative(12f, 12f, 0f, false, false, 16.81f, -2.38f)
                arcToRelative(48f, 48f, 0f, false, true, 76.81f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 16.8f, 2.39f)
                arcToRelative(12.24f, 12.24f, 0f, false, false, 2.38f, -2.39f)
                horizontalLineToRelative(0f)
                arcToRelative(48f, 48f, 0f, false, true, 76.81f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 19.19f, -14.41f)
                arcToRelative(72f, 72f, 0f, false, false, -25.3f, -21.22f)
                arcToRelative(40f, 40f, 0f, true, false, -64.58f, 0f)
                arcTo(71f, 71f, 0f, false, false, 128f, 94.31f)
                arcToRelative(71f, 71f, 0f, false, false, -15.71f, -10.74f)
                arcToRelative(40f, 40f, 0f, true, false, -64.58f, 0f)
                arcToRelative(72f, 72f, 0f, false, false, -25.3f, 21.22f)
                arcTo(12f, 12f, 0f, false, false, 24.79f, 121.59f)
                close()
                moveTo(176f, 44f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 176f, 44f)
                close()
                moveTo(80f, 44f)
                arcTo(16f, 16f, 0f, true, true, 64f, 60f)
                arcTo(16f, 16f, 0f, false, true, 80f, 44f)
                close()
                moveTo(208.29f, 195.57f)
                arcToRelative(40f, 40f, 0f, true, false, -64.58f, 0f)
                arcTo(71.31f, 71.31f, 0f, false, false, 128f, 206.3f)
                arcToRelative(71.31f, 71.31f, 0f, false, false, -15.71f, -10.73f)
                arcToRelative(40f, 40f, 0f, true, false, -64.58f, 0f)
                arcToRelative(72f, 72f, 0f, false, false, -25.3f, 21.22f)
                arcTo(12f, 12f, 0f, false, false, 41.6f, 231.21f)
                arcToRelative(48f, 48f, 0f, false, true, 76.81f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 16.8f, 2.39f)
                arcToRelative(12.24f, 12.24f, 0f, false, false, 2.38f, -2.39f)
                horizontalLineToRelative(0f)
                arcToRelative(48f, 48f, 0f, false, true, 76.81f, 0f)
                arcToRelative(12f, 12f, 0f, true, false, 19.19f, -14.41f)
                arcTo(71.91f, 71.91f, 0f, false, false, 208.29f, 195.57f)
                close()
                moveTo(80f, 156f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 80f, 156f)
                close()
                moveToRelative(96f, 0f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, 16f)
                arcTo(16f, 16f, 0f, false, true, 176f, 156f)
                close()
            }
        }.build()
        return _UsersFour!!
    }

@Suppress("ObjectPropertyName")
private var _UsersFour: ImageVector? = null

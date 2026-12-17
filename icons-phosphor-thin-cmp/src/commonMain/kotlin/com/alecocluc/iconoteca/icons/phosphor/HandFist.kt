package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.HandFist: ImageVector
    get() {
        if (_HandFist != null) {
            return _HandFist!!
        }
        _HandFist = ImageVector.Builder(
            name = "HandFist",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 84f)
                horizontalLineTo(180f)
                verticalLineTo(64f)
                arcToRelative(28f, 28f, 0f, false, false, -52f, -14.41f)
                arcTo(28f, 28f, 0f, false, false, 76f, 64f)
                verticalLineToRelative(4.43f)
                arcTo(28f, 28f, 0f, false, false, 28f, 88f)
                verticalLineToRelative(40f)
                arcToRelative(100f, 100f, 0f, false, false, 200f, 0f)
                verticalLineTo(112f)
                arcTo(28f, 28f, 0f, false, false, 200f, 84f)
                close()
                moveTo(152f, 44f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                verticalLineTo(84f)
                horizontalLineTo(136f)
                arcToRelative(11.8f, 11.8f, 0f, false, false, -4f, 0.7f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, true, 152f, 44f)
                close()
                moveTo(84f, 64f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(20f, 20f, 0f, false, true, -40f, 0f)
                close()
                moveTo(36f, 88f)
                arcToRelative(20f, 20f, 0f, false, true, 40f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(20f, 20f, 0f, false, true, -40f, 0f)
                close()
                moveToRelative(184f, 40f)
                arcToRelative(92f, 92f, 0f, false, true, -184f, 0f)
                verticalLineToRelative(-4.42f)
                arcToRelative(28f, 28f, 0f, false, false, 44f, -5.17f)
                arcToRelative(28f, 28f, 0f, false, false, 45.73f, 3.23f)
                arcToRelative(28.11f, 28.11f, 0f, false, false, 18.59f, 17.29f)
                arcTo(44f, 44f, 0f, false, false, 124f, 176f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                arcToRelative(36f, 36f, 0f, false, true, 36f, -36f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(152f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(64f)
                arcToRelative(20f, 20f, 0f, false, true, 20f, 20f)
                close()
            }
        }.build()
        return _HandFist!!
    }

@Suppress("ObjectPropertyName")
private var _HandFist: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Video: ImageVector
    get() {
        if (_Video != null) {
            return _Video!!
        }
        _Video = ImageVector.Builder(
            name = "Video",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(224f)
                arcTo(8f, 8f, 0f, false, true, 232f, 208f)
                close()
                moveToRelative(0f, -152f)
                verticalLineTo(168f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(56f)
                arcTo(16f, 16f, 0f, false, true, 40f, 40f)
                horizontalLineTo(216f)
                arcTo(16f, 16f, 0f, false, true, 232f, 56f)
                close()
                moveToRelative(-68f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, -3.71f, -6.75f)
                lineToRelative(-44f, -28f)
                arcTo(8f, 8f, 0f, false, false, 104f, 84f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 12.29f, 6.75f)
                lineToRelative(44f, -28f)
                arcTo(8f, 8f, 0f, false, false, 164f, 112f)
                close()
            }
        }.build()
        return _Video!!
    }

@Suppress("ObjectPropertyName")
private var _Video: ImageVector? = null

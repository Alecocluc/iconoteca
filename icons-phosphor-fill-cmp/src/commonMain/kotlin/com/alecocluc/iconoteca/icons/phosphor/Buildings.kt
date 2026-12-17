package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Buildings: ImageVector
    get() {
        if (_Buildings != null) {
            return _Buildings!!
        }
        _Buildings = ImageVector.Builder(
            name = "Buildings",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(239.73f, 208f)
                horizontalLineTo(224f)
                verticalLineTo(96f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(164f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(208f)
                horizontalLineTo(144f)
                verticalLineTo(32.41f)
                arcToRelative(16.43f, 16.43f, 0f, false, false, -6.16f, -13f)
                arcToRelative(16f, 16f, 0f, false, false, -18.72f, -0.69f)
                lineTo(39.12f, 72f)
                arcTo(16f, 16f, 0f, false, false, 32f, 85.34f)
                verticalLineTo(208f)
                horizontalLineTo(16.27f)
                arcTo(8.18f, 8.18f, 0f, false, false, 8f, 215.47f)
                arcTo(8f, 8f, 0f, false, false, 16f, 224f)
                horizontalLineTo(240f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8.53f)
                arcTo(8.18f, 8.18f, 0f, false, false, 239.73f, 208f)
                close()
                moveTo(76f, 184f)
                arcToRelative(8f, 8f, 0f, false, true, -8.53f, 8f)
                arcTo(8.18f, 8.18f, 0f, false, true, 60f, 183.72f)
                verticalLineTo(168.27f)
                arcTo(8.19f, 8.19f, 0f, false, true, 67.47f, 160f)
                arcTo(8f, 8f, 0f, false, true, 76f, 168f)
                close()
                moveToRelative(0f, -56f)
                arcToRelative(8f, 8f, 0f, false, true, -8.53f, 8f)
                arcTo(8.19f, 8.19f, 0f, false, true, 60f, 127.72f)
                verticalLineTo(112.27f)
                arcTo(8.19f, 8.19f, 0f, false, true, 67.47f, 104f)
                arcTo(8f, 8f, 0f, false, true, 76f, 112f)
                close()
                moveToRelative(40f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, -8.53f, 8f)
                arcToRelative(8.18f, 8.18f, 0f, false, true, -7.47f, -8.26f)
                verticalLineTo(168.27f)
                arcToRelative(8.19f, 8.19f, 0f, false, true, 7.47f, -8.26f)
                arcToRelative(8f, 8f, 0f, false, true, 8.53f, 8f)
                close()
                moveToRelative(0f, -56f)
                arcToRelative(8f, 8f, 0f, false, true, -8.53f, 8f)
                arcToRelative(8.19f, 8.19f, 0f, false, true, -7.47f, -8.26f)
                verticalLineTo(112.27f)
                arcToRelative(8.19f, 8.19f, 0f, false, true, 7.47f, -8.26f)
                arcToRelative(8f, 8f, 0f, false, true, 8.53f, 8f)
                close()
            }
        }.build()
        return _Buildings!!
    }

@Suppress("ObjectPropertyName")
private var _Buildings: ImageVector? = null

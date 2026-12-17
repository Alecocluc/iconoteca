package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Video: ImageVector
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
                moveTo(163.33f, 107f)
                lineToRelative(-48f, -32f)
                arcTo(6f, 6f, 0f, false, false, 106f, 80f)
                verticalLineToRelative(64f)
                arcToRelative(6f, 6f, 0f, false, false, 9.33f, 5f)
                lineToRelative(48f, -32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -10f)
                close()
                moveTo(118f, 132.79f)
                verticalLineTo(91.21f)
                lineTo(149.18f, 112f)
                close()
                moveTo(216f, 42f)
                horizontalLineTo(40f)
                arcTo(14f, 14f, 0f, false, false, 26f, 56f)
                verticalLineTo(168f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 216f, 42f)
                close()
                moveToRelative(2f, 126f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(216f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(12f, 40f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(224f)
                arcTo(6f, 6f, 0f, false, true, 230f, 208f)
                close()
            }
        }.build()
        return _Video!!
    }

@Suppress("ObjectPropertyName")
private var _Video: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Files: ImageVector
    get() {
        if (_Files != null) {
            return _Files!!
        }
        _Files = ImageVector.Builder(
            name = "Files",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.66f, 66.34f)
                lineToRelative(-40f, -40f)
                arcTo(8f, 8f, 0f, false, false, 168f, 24f)
                horizontalLineTo(88f)
                arcTo(16f, 16f, 0f, false, false, 72f, 40f)
                verticalLineTo(56f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 72f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(168f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(200f)
                horizontalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(72f)
                arcTo(8f, 8f, 0f, false, false, 213.66f, 66.34f)
                close()
                moveTo(136f, 192f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(0f, -32f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(64f, 24f)
                horizontalLineTo(184f)
                verticalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, -2.34f, -5.66f)
                lineToRelative(-40f, -40f)
                arcTo(8f, 8f, 0f, false, false, 136f, 56f)
                horizontalLineTo(88f)
                verticalLineTo(40f)
                horizontalLineToRelative(76.69f)
                lineTo(200f, 75.31f)
                close()
            }
        }.build()
        return _Files!!
    }

@Suppress("ObjectPropertyName")
private var _Files: ImageVector? = null

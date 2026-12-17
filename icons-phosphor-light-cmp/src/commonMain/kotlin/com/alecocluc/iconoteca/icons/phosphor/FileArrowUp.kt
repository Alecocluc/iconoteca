package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.FileArrowUp: ImageVector
    get() {
        if (_FileArrowUp != null) {
            return _FileArrowUp!!
        }
        _FileArrowUp = ImageVector.Builder(
            name = "FileArrowUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212.24f, 83.76f)
                lineToRelative(-56f, -56f)
                arcTo(6f, 6f, 0f, false, false, 152f, 26f)
                horizontalLineTo(56f)
                arcTo(14f, 14f, 0f, false, false, 42f, 40f)
                verticalLineTo(216f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(200f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(88f)
                arcTo(6f, 6f, 0f, false, false, 212.24f, 83.76f)
                close()
                moveTo(158f, 46.48f)
                lineTo(193.52f, 82f)
                horizontalLineTo(158f)
                close()
                moveTo(200f, 218f)
                horizontalLineTo(56f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineToRelative(90f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(50f)
                verticalLineTo(216f)
                arcTo(2f, 2f, 0f, false, true, 200f, 218f)
                close()
                moveToRelative(-43.76f, -78.24f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineTo(134f, 134.49f)
                verticalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(134.49f)
                lineToRelative(-13.76f, 13.75f)
                arcToRelative(6f, 6f, 0f, false, true, -8.48f, -8.48f)
                lineToRelative(24f, -24f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 0f)
                close()
            }
        }.build()
        return _FileArrowUp!!
    }

@Suppress("ObjectPropertyName")
private var _FileArrowUp: ImageVector? = null

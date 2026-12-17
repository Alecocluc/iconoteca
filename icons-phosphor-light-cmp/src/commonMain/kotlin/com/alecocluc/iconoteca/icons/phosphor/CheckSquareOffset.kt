package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CheckSquareOffset: ImageVector
    get() {
        if (_CheckSquareOffset != null) {
            return _CheckSquareOffset!!
        }
        _CheckSquareOffset = ImageVector.Builder(
            name = "CheckSquareOffset",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222f, 48f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(136f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(72f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, true, 48f, 34f)
                horizontalLineTo(208f)
                arcTo(14f, 14f, 0f, false, true, 222f, 48f)
                close()
                moveTo(115.76f, 155.76f)
                lineTo(64f, 207.51f)
                lineTo(44.24f, 187.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                lineToRelative(24f, 24f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 0f)
                lineToRelative(56f, -56f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, -8.48f)
                close()
            }
        }.build()
        return _CheckSquareOffset!!
    }

@Suppress("ObjectPropertyName")
private var _CheckSquareOffset: ImageVector? = null

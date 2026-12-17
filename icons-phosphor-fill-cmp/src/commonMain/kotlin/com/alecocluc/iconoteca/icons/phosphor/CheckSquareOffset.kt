package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CheckSquareOffset: ImageVector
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
                moveTo(125.66f, 165.66f)
                lineToRelative(-56f, 56f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-24f, -24f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(64f, 204.69f)
                lineToRelative(50.34f, -50.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                close()
                moveTo(208f, 32f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(156.23f)
                arcToRelative(4f, 4f, 0f, false, false, 4.41f, 4f)
                arcToRelative(32f, 32f, 0f, false, true, 26.22f, 9.16f)
                arcToRelative(1.93f, 1.93f, 0f, false, false, 2.74f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(32f, 32f, 0f, false, true, 45.26f, 45.26f)
                lineToRelative(-34.55f, 34.54f)
                arcToRelative(4f, 4f, 0f, false, false, 2.83f, 6.83f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
            }
        }.build()
        return _CheckSquareOffset!!
    }

@Suppress("ObjectPropertyName")
private var _CheckSquareOffset: ImageVector? = null

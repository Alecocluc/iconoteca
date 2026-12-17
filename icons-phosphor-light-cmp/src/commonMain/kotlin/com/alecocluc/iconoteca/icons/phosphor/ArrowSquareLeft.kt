package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowSquareLeft: ImageVector
    get() {
        if (_ArrowSquareLeft != null) {
            return _ArrowSquareLeft!!
        }
        _ArrowSquareLeft = ImageVector.Builder(
            name = "ArrowSquareLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 34f)
                horizontalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 34f, 48f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 208f, 34f)
                close()
                moveToRelative(2f, 174f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(-36f, -80f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(102.49f)
                lineToRelative(21.75f, 21.76f)
                arcToRelative(6f, 6f, 0f, true, true, -8.48f, 8.48f)
                lineToRelative(-32f, -32f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -8.48f)
                lineToRelative(32f, -32f)
                arcToRelative(6f, 6f, 0f, false, true, 8.48f, 8.48f)
                lineTo(102.49f, 122f)
                horizontalLineTo(168f)
                arcTo(6f, 6f, 0f, false, true, 174f, 128f)
                close()
            }
        }.build()
        return _ArrowSquareLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSquareLeft: ImageVector? = null

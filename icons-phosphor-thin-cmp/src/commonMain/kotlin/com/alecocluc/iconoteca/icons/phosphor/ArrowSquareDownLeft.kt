package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowSquareDownLeft: ImageVector
    get() {
        if (_ArrowSquareDownLeft != null) {
            return _ArrowSquareDownLeft!!
        }
        _ArrowSquareDownLeft = ImageVector.Builder(
            name = "ArrowSquareDownLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 36f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 48f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 208f, 36f)
                close()
                moveToRelative(4f, 172f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(162.83f, 93.17f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                lineTo(105.66f, 156f)
                horizontalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(38.34f)
                lineToRelative(57.17f, -57.17f)
                arcTo(4f, 4f, 0f, false, true, 162.83f, 93.17f)
                close()
            }
        }.build()
        return _ArrowSquareDownLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSquareDownLeft: ImageVector? = null

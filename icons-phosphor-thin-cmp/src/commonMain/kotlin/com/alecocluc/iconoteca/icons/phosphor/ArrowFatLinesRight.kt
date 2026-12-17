package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowFatLinesRight: ImageVector
    get() {
        if (_ArrowFatLinesRight != null) {
            return _ArrowFatLinesRight!!
        }
        _ArrowFatLinesRight = ImageVector.Builder(
            name = "ArrowFatLinesRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(234.83f, 125.17f)
                lineToRelative(-96f, -96f)
                arcTo(4f, 4f, 0f, false, false, 132f, 32f)
                verticalLineTo(76f)
                horizontalLineTo(104f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(28f)
                verticalLineToRelative(44f)
                arcToRelative(4f, 4f, 0f, false, false, 2.47f, 3.7f)
                arcToRelative(4f, 4f, 0f, false, false, 4.36f, -0.87f)
                lineToRelative(96f, -96f)
                arcTo(4f, 4f, 0f, false, false, 234.83f, 125.17f)
                close()
                moveTo(140f, 214.34f)
                verticalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(108f)
                verticalLineTo(84f)
                horizontalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(41.66f)
                lineTo(226.34f, 128f)
                close()
                moveTo(44f, 80f)
                verticalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(32f, 0f)
                verticalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _ArrowFatLinesRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatLinesRight: ImageVector? = null

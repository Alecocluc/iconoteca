package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowLineRight: ImageVector
    get() {
        if (_ArrowLineRight != null) {
            return _ArrowLineRight!!
        }
        _ArrowLineRight = ImageVector.Builder(
            name = "ArrowLineRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(186.83f, 125.17f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                lineToRelative(-72f, 72f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(174.34f, 132f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(174.34f)
                lineTo(109.17f, 58.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                close()
                moveTo(216f, 36f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(40f)
                arcTo(4f, 4f, 0f, false, false, 216f, 36f)
                close()
            }
        }.build()
        return _ArrowLineRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLineRight: ImageVector? = null

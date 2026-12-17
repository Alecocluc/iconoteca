package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowsVertical: ImageVector
    get() {
        if (_ArrowsVertical != null) {
            return _ArrowsVertical!!
        }
        _ArrowsVertical = ImageVector.Builder(
            name = "ArrowsVertical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(160f, 56f)
                horizontalLineTo(96f)
                lineToRelative(32f, -32f)
                close()
                moveTo(128f, 232f)
                lineToRelative(32f, -32f)
                horizontalLineTo(96f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 192f)
                horizontalLineTo(136f)
                verticalLineTo(64f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
                lineToRelative(-32f, -32f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-32f, 32f)
                arcTo(8f, 8f, 0f, false, false, 96f, 64f)
                horizontalLineToRelative(24f)
                verticalLineTo(192f)
                horizontalLineTo(96f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineToRelative(32f, 32f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(32f, -32f)
                arcTo(8f, 8f, 0f, false, false, 160f, 192f)
                close()
                moveTo(128f, 35.31f)
                lineTo(140.69f, 48f)
                horizontalLineTo(115.31f)
                close()
                moveToRelative(0f, 185.38f)
                lineTo(115.31f, 208f)
                horizontalLineToRelative(25.38f)
                close()
            }
        }.build()
        return _ArrowsVertical!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsVertical: ImageVector? = null

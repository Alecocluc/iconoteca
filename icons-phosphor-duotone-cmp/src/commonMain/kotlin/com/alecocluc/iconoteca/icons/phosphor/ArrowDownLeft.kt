package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowDownLeft: ImageVector
    get() {
        if (_ArrowDownLeft != null) {
            return _ArrowDownLeft!!
        }
        _ArrowDownLeft = ImageVector.Builder(
            name = "ArrowDownLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(168f, 192f)
                horizontalLineTo(64f)
                verticalLineTo(88f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(197.66f, 58.34f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineTo(116f, 128.69f)
                lineTo(69.66f, 82.34f)
                arcTo(8f, 8f, 0f, false, false, 56f, 88f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
                lineTo(127.31f, 140f)
                lineToRelative(70.35f, -70.34f)
                arcTo(8f, 8f, 0f, false, false, 197.66f, 58.34f)
                close()
                moveTo(72f, 184f)
                verticalLineTo(107.31f)
                lineToRelative(38.34f, 38.34f)
                horizontalLineToRelative(0f)
                lineTo(148.69f, 184f)
                close()
            }
        }.build()
        return _ArrowDownLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownLeft: ImageVector? = null

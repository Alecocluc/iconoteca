package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowsIn: ImageVector
    get() {
        if (_ArrowsIn != null) {
            return _ArrowsIn!!
        }
        _ArrowsIn = ImageVector.Builder(
            name = "ArrowsIn",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(144f, 104f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineTo(84.69f)
                lineToRelative(42.34f, -42.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineTo(171.31f, 96f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(152f)
                arcTo(8f, 8f, 0f, false, true, 144f, 104f)
                close()
                moveToRelative(-40f, 40f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(84.69f)
                lineTo(42.34f, 202.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineTo(96f, 171.31f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(152f)
                arcTo(8f, 8f, 0f, false, false, 104f, 144f)
                close()
                moveToRelative(67.31f, 16f)
                horizontalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(171.31f)
                lineToRelative(42.34f, 42.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                close()
                moveTo(104f, 56f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(84.69f)
                lineTo(53.66f, 42.34f)
                arcTo(8f, 8f, 0f, false, false, 42.34f, 53.66f)
                lineTo(84.69f, 96f)
                horizontalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(64f)
                arcTo(8f, 8f, 0f, false, false, 104f, 56f)
                close()
            }
        }.build()
        return _ArrowsIn!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsIn: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowsIn: ImageVector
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
                moveTo(148f, 104f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(94.34f)
                lineToRelative(49.17f, -49.17f)
                arcToRelative(4f, 4f, 0f, true, true, 5.66f, 5.66f)
                lineTo(161.66f, 100f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(152f)
                arcTo(4f, 4f, 0f, false, true, 148f, 104f)
                close()
                moveToRelative(-44f, 44f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(94.34f)
                lineTo(45.17f, 205.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineTo(100f, 161.66f)
                verticalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(152f)
                arcTo(4f, 4f, 0f, false, false, 104f, 148f)
                close()
                moveToRelative(57.66f, 8f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(161.66f)
                lineToRelative(49.17f, 49.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, -5.66f)
                close()
                moveTo(104f, 60f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(94.34f)
                lineTo(50.83f, 45.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineTo(94.34f, 100f)
                horizontalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(64f)
                arcTo(4f, 4f, 0f, false, false, 104f, 60f)
                close()
            }
        }.build()
        return _ArrowsIn!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsIn: ImageVector? = null

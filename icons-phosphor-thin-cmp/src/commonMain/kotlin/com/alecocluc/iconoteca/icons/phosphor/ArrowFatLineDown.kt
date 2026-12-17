package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowFatLineDown: ImageVector
    get() {
        if (_ArrowFatLineDown != null) {
            return _ArrowFatLineDown!!
        }
        _ArrowFatLineDown = ImageVector.Builder(
            name = "ArrowFatLineDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(227.7f, 134.47f)
                arcTo(4f, 4f, 0f, false, false, 224f, 132f)
                horizontalLineTo(180f)
                verticalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(60f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, false, -2.83f, 6.83f)
                lineToRelative(96f, 96f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 0f)
                lineToRelative(96f, -96f)
                arcTo(4f, 4f, 0f, false, false, 227.7f, 134.47f)
                close()
                moveTo(128f, 226.34f)
                lineTo(41.66f, 140f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(76f)
                horizontalLineToRelative(88f)
                verticalLineToRelative(60f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(38.34f)
                close()
                moveTo(76f, 40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(80f)
                arcTo(4f, 4f, 0f, false, true, 76f, 40f)
                close()
            }
        }.build()
        return _ArrowFatLineDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatLineDown: ImageVector? = null

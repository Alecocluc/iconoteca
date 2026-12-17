package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowFatDown: ImageVector
    get() {
        if (_ArrowFatDown != null) {
            return _ArrowFatDown!!
        }
        _ArrowFatDown = ImageVector.Builder(
            name = "ArrowFatDown",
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
                verticalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineTo(88f)
                arcTo(12f, 12f, 0f, false, false, 76f, 48f)
                verticalLineToRelative(84f)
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
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(88f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(38.34f)
                close()
            }
        }.build()
        return _ArrowFatDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatDown: ImageVector? = null

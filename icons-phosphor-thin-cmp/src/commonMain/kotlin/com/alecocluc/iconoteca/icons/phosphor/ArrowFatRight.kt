package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowFatRight: ImageVector
    get() {
        if (_ArrowFatRight != null) {
            return _ArrowFatRight!!
        }
        _ArrowFatRight = ImageVector.Builder(
            name = "ArrowFatRight",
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
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 88f)
                verticalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(84f)
                verticalLineToRelative(44f)
                arcToRelative(4f, 4f, 0f, false, false, 2.47f, 3.7f)
                arcToRelative(4f, 4f, 0f, false, false, 4.36f, -0.87f)
                lineToRelative(96f, -96f)
                arcTo(4f, 4f, 0f, false, false, 234.83f, 125.17f)
                close()
                moveTo(140f, 214.34f)
                verticalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(88f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(41.66f)
                lineTo(226.34f, 128f)
                close()
            }
        }.build()
        return _ArrowFatRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatRight: ImageVector? = null

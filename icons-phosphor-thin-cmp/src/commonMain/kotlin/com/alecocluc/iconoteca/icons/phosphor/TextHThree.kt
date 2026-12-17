package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TextHThree: ImageVector
    get() {
        if (_TextHThree != null) {
            return _TextHThree!!
        }
        _TextHThree = ImageVector.Builder(
            name = "TextHThree",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244f, 180f)
                arcToRelative(32f, 32f, 0f, false, true, -54.86f, 22.4f)
                arcToRelative(4f, 4f, 0f, false, true, 5.72f, -5.6f)
                arcTo(24f, 24f, 0f, true, false, 212f, 156f)
                arcToRelative(4f, 4f, 0f, false, true, -3.28f, -6.29f)
                lineTo(232.32f, 116f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, 3.28f, 6.29f)
                lineTo(219.12f, 148.8f)
                arcTo(32.06f, 32.06f, 0f, false, true, 244f, 180f)
                close()
                moveTo(144f, 52f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(56f)
                horizontalLineTo(44f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(120f)
                horizontalLineToRelative(96f)
                verticalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(56f)
                arcTo(4f, 4f, 0f, false, false, 144f, 52f)
                close()
            }
        }.build()
        return _TextHThree!!
    }

@Suppress("ObjectPropertyName")
private var _TextHThree: ImageVector? = null

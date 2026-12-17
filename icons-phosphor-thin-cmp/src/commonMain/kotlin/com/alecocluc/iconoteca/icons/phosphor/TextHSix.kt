package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TextHSix: ImageVector
    get() {
        if (_TextHSix != null) {
            return _TextHSix!!
        }
        _TextHSix = ImageVector.Builder(
            name = "TextHSix",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 148f)
                arcToRelative(32.08f, 32.08f, 0f, false, false, -9.75f, 1.52f)
                lineToRelative(21.18f, -35.47f)
                arcToRelative(4f, 4f, 0f, false, false, -6.86f, -4.1f)
                lineToRelative(-32.25f, 54f)
                arcToRelative(0.89f, 0.89f, 0f, false, false, -0.08f, 0.17f)
                arcTo(32f, 32f, 0f, true, false, 212f, 148f)
                close()
                moveToRelative(0f, 56f)
                arcToRelative(24f, 24f, 0f, true, true, 24f, -24f)
                arcTo(24f, 24f, 0f, false, true, 212f, 204f)
                close()
                moveTo(148f, 56f)
                verticalLineTo(176f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(120f)
                horizontalLineTo(44f)
                verticalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(56f)
                horizontalLineToRelative(96f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _TextHSix!!
    }

@Suppress("ObjectPropertyName")
private var _TextHSix: ImageVector? = null

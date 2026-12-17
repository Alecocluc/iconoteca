package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.TextHFour: ImageVector
    get() {
        if (_TextHFour != null) {
            return _TextHFour!!
        }
        _TextHFour = ImageVector.Builder(
            name = "TextHFour",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(252f, 176f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(236f)
                verticalLineToRelative(28f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(180f)
                horizontalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, true, -3.79f, -5.26f)
                lineToRelative(24f, -72f)
                arcToRelative(4f, 4f, 0f, true, true, 7.58f, 2.52f)
                lineTo(189.55f, 172f)
                horizontalLineTo(228f)
                verticalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(28f)
                horizontalLineToRelative(12f)
                arcTo(4f, 4f, 0f, false, true, 252f, 176f)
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
        return _TextHFour!!
    }

@Suppress("ObjectPropertyName")
private var _TextHFour: ImageVector? = null

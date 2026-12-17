package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TextHFour: ImageVector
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
                moveTo(256f, 176f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(188f)
                horizontalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, true, -11.38f, -15.79f)
                lineToRelative(24f, -72f)
                arcToRelative(12f, 12f, 0f, false, true, 22.76f, 7.58f)
                lineTo(200.65f, 164f)
                horizontalLineTo(220f)
                verticalLineTo(144f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(20f)
                arcTo(12f, 12f, 0f, false, true, 256f, 176f)
                close()
                moveTo(144f, 44f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(48f)
                horizontalLineTo(52f)
                verticalLineTo(56f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(128f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 144f, 44f)
                close()
            }
        }.build()
        return _TextHFour!!
    }

@Suppress("ObjectPropertyName")
private var _TextHFour: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GitDiff: ImageVector
    get() {
        if (_GitDiff != null) {
            return _GitDiff!!
        }
        _GitDiff = ImageVector.Builder(
            name = "GitDiff",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(112f, 148f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(19f)
                lineTo(78.54f, 157.57f)
                arcTo(35.76f, 35.76f, 0f, false, true, 68f, 132.12f)
                verticalLineTo(97.94f)
                arcToRelative(36f, 36f, 0f, true, false, -24f, 0f)
                verticalLineToRelative(34.18f)
                arcToRelative(59.61f, 59.61f, 0f, false, false, 17.57f, 42.42f)
                lineTo(83f, 196f)
                horizontalLineTo(64f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(160f)
                arcTo(12f, 12f, 0f, false, false, 112f, 148f)
                close()
                moveTo(56f, 52f)
                arcTo(12f, 12f, 0f, true, true, 44f, 64f)
                arcTo(12f, 12f, 0f, false, true, 56f, 52f)
                close()
                moveTo(212f, 158.06f)
                verticalLineTo(123.88f)
                arcToRelative(59.61f, 59.61f, 0f, false, false, -17.57f, -42.42f)
                lineTo(173f, 60f)
                horizontalLineToRelative(19f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(144f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(77f)
                lineToRelative(21.46f, 21.46f)
                arcTo(35.76f, 35.76f, 0f, false, true, 188f, 123.88f)
                verticalLineToRelative(34.18f)
                arcToRelative(36f, 36f, 0f, true, false, 24f, 0f)
                close()
                moveTo(200f, 204f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 200f, 204f)
                close()
            }
        }.build()
        return _GitDiff!!
    }

@Suppress("ObjectPropertyName")
private var _GitDiff: ImageVector? = null

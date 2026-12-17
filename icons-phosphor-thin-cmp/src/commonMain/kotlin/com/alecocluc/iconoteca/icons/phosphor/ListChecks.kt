package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ListChecks: ImageVector
    get() {
        if (_ListChecks != null) {
            return _ListChecks!!
        }
        _ListChecks = ImageVector.Builder(
            name = "ListChecks",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 128f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(128f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(88f)
                arcTo(4f, 4f, 0f, false, true, 220f, 128f)
                close()
                moveTo(128f, 68f)
                horizontalLineToRelative(88f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(128f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveToRelative(88f, 120f)
                horizontalLineTo(128f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(88f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(85.17f, 45.17f)
                lineTo(56f, 74.34f)
                lineTo(42.83f, 61.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineToRelative(16f, 16f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, -5.66f)
                close()
                moveToRelative(0f, 64f)
                lineTo(56f, 138.34f)
                lineTo(42.83f, 125.17f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, 5.66f)
                lineToRelative(16f, 16f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, -5.66f)
                close()
                moveToRelative(0f, 64f)
                lineTo(56f, 202.34f)
                lineTo(42.83f, 189.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineToRelative(16f, 16f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 0f)
                lineToRelative(32f, -32f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, -5.66f)
                close()
            }
        }.build()
        return _ListChecks!!
    }

@Suppress("ObjectPropertyName")
private var _ListChecks: ImageVector? = null

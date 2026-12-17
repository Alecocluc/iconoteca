package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Info: ImageVector
    get() {
        if (_Info != null) {
            return _Info!!
        }
        _Info = ImageVector.Builder(
            name = "Info",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 176f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(128f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                arcTo(4f, 4f, 0f, false, true, 140f, 176f)
                close()
                moveTo(124f, 92f)
                arcToRelative(8f, 8f, 0f, true, false, -8f, -8f)
                arcTo(8f, 8f, 0f, false, false, 124f, 92f)
                close()
                moveToRelative(104f, 36f)
                arcTo(100f, 100f, 0f, true, true, 128f, 28f)
                arcTo(100.11f, 100.11f, 0f, false, true, 228f, 128f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(92f, 92f, 0f, true, false, -92f, 92f)
                arcTo(92.1f, 92.1f, 0f, false, false, 220f, 128f)
                close()
            }
        }.build()
        return _Info!!
    }

@Suppress("ObjectPropertyName")
private var _Info: ImageVector? = null

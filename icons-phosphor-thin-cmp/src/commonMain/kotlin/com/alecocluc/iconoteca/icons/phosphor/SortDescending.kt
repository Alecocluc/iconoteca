package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.SortDescending: ImageVector
    get() {
        if (_SortDescending != null) {
            return _SortDescending!!
        }
        _SortDescending = ImageVector.Builder(
            name = "SortDescending",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(44f, 128f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(72f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(48f)
                arcTo(4f, 4f, 0f, false, true, 44f, 128f)
                close()
                moveToRelative(4f, -60f)
                horizontalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveTo(184f, 188f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(226.83f, 85.17f)
                lineToRelative(-40f, -40f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 0f)
                lineToRelative(-40f, 40f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineTo(180f, 57.66f)
                verticalLineTo(144f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(57.66f)
                lineToRelative(33.17f, 33.17f)
                arcToRelative(4f, 4f, 0f, true, false, 5.66f, -5.66f)
                close()
            }
        }.build()
        return _SortDescending!!
    }

@Suppress("ObjectPropertyName")
private var _SortDescending: ImageVector? = null

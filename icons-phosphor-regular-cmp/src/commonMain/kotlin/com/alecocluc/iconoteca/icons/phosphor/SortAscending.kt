package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.SortAscending: ImageVector
    get() {
        if (_SortAscending != null) {
            return _SortAscending!!
        }
        _SortAscending = ImageVector.Builder(
            name = "SortAscending",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(72f)
                arcTo(8f, 8f, 0f, false, true, 128f, 128f)
                close()
                moveTo(48f, 72f)
                horizontalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(56f, 112f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(125.66f, -21.66f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineTo(192f, 188.69f)
                verticalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(76.69f)
                lineToRelative(-26.34f, -26.35f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 11.32f)
                lineToRelative(40f, 40f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 0f)
                lineToRelative(40f, -40f)
                arcTo(8f, 8f, 0f, false, false, 229.66f, 162.34f)
                close()
            }
        }.build()
        return _SortAscending!!
    }

@Suppress("ObjectPropertyName")
private var _SortAscending: ImageVector? = null

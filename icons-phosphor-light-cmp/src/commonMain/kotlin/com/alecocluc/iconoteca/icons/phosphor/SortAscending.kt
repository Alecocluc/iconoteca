package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SortAscending: ImageVector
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
                moveTo(126f, 128f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(72f)
                arcTo(6f, 6f, 0f, false, true, 126f, 128f)
                close()
                moveTo(48f, 70f)
                horizontalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveToRelative(56f, 116f)
                horizontalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(56f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(124.24f, -22.24f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 0f)
                lineTo(190f, 193.51f)
                verticalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(81.51f)
                lineToRelative(-29.76f, -29.75f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                lineToRelative(40f, 40f)
                arcToRelative(6f, 6f, 0f, false, false, 8.48f, 0f)
                lineToRelative(40f, -40f)
                arcTo(6f, 6f, 0f, false, false, 228.24f, 163.76f)
                close()
            }
        }.build()
        return _SortAscending!!
    }

@Suppress("ObjectPropertyName")
private var _SortAscending: ImageVector? = null

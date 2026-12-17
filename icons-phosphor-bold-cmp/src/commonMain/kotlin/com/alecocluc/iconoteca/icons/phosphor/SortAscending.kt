package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SortAscending: ImageVector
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
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(68f)
                arcTo(12f, 12f, 0f, false, true, 128f, 128f)
                close()
                moveTo(48f, 76f)
                horizontalLineTo(180f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveToRelative(52f, 104f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(52f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(132.49f, -20.49f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineTo(196f, 179f)
                verticalLineTo(112f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(67f)
                lineToRelative(-19.51f, -19.52f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineToRelative(40f, 40f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineToRelative(40f, -40f)
                arcTo(12f, 12f, 0f, false, false, 232.49f, 159.51f)
                close()
            }
        }.build()
        return _SortAscending!!
    }

@Suppress("ObjectPropertyName")
private var _SortAscending: ImageVector? = null

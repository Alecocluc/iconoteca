package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SortDescending: ImageVector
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
                moveTo(36f, 128f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(68f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, true, 36f, 128f)
                close()
                moveTo(48f, 76f)
                horizontalLineToRelative(52f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveTo(180f, 180f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(180f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(232.49f, 79.51f)
                lineToRelative(-40f, -40f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineToRelative(-40f, 40f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineTo(172f, 77f)
                verticalLineToRelative(67f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(77f)
                lineToRelative(19.51f, 19.52f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                close()
            }
        }.build()
        return _SortDescending!!
    }

@Suppress("ObjectPropertyName")
private var _SortDescending: ImageVector? = null

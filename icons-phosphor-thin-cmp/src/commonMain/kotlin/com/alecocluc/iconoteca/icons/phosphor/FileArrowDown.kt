package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FileArrowDown: ImageVector
    get() {
        if (_FileArrowDown != null) {
            return _FileArrowDown!!
        }
        _FileArrowDown = ImageVector.Builder(
            name = "FileArrowDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210.83f, 85.17f)
                lineToRelative(-56f, -56f)
                arcTo(4f, 4f, 0f, false, false, 152f, 28f)
                horizontalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 44f, 40f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(88f)
                arcTo(4f, 4f, 0f, false, false, 210.83f, 85.17f)
                close()
                moveTo(156f, 41.65f)
                lineTo(198.34f, 84f)
                horizontalLineTo(156f)
                close()
                moveTo(200f, 220f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(92f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(52f)
                verticalLineTo(216f)
                arcTo(4f, 4f, 0f, false, true, 200f, 220f)
                close()
                moveToRelative(-45.17f, -62.83f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                lineToRelative(-24f, 24f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineToRelative(-24f, -24f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(124f, 174.34f)
                verticalLineTo(120f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(54.34f)
                lineToRelative(17.17f, -17.17f)
                arcTo(4f, 4f, 0f, false, true, 154.83f, 157.17f)
                close()
            }
        }.build()
        return _FileArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _FileArrowDown: ImageVector? = null

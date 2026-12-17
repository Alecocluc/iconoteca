package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.FileMagnifyingGlass: ImageVector
    get() {
        if (_FileMagnifyingGlass != null) {
            return _FileMagnifyingGlass!!
        }
        _FileMagnifyingGlass = ImageVector.Builder(
            name = "FileMagnifyingGlass",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216.49f, 79.52f)
                lineToRelative(-56f, -56f)
                arcTo(12f, 12f, 0f, false, false, 152f, 20f)
                horizontalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 36f, 40f)
                verticalLineTo(216f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(88f)
                arcTo(12f, 12f, 0f, false, false, 216.49f, 79.52f)
                close()
                moveTo(183f, 80f)
                horizontalLineTo(160f)
                verticalLineTo(57f)
                close()
                moveTo(60f, 212f)
                verticalLineTo(44f)
                horizontalLineToRelative(76f)
                verticalLineTo(92f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(48f)
                verticalLineTo(212f)
                close()
                moveToRelative(96.48f, -48.49f)
                arcToRelative(36f, 36f, 0f, true, false, -17f, 17f)
                lineToRelative(12f, 12f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                close()
                moveTo(112f, 148f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 112f, 148f)
                close()
            }
        }.build()
        return _FileMagnifyingGlass!!
    }

@Suppress("ObjectPropertyName")
private var _FileMagnifyingGlass: ImageVector? = null

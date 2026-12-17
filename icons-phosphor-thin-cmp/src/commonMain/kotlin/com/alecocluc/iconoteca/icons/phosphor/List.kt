package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.List: ImageVector
    get() {
        if (_List != null) {
            return _List!!
        }
        _List = ImageVector.Builder(
            name = "List",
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
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(216f)
                arcTo(4f, 4f, 0f, false, true, 220f, 128f)
                close()
                moveTo(40f, 68f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveTo(216f, 188f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
        }.build()
        return _List!!
    }

@Suppress("ObjectPropertyName")
private var _List: ImageVector? = null

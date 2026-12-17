package com.alecocluc.iconoteca.icons.heroicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Heroicons.Mini.ArrowLongRight: ImageVector
    get() {
        if (_ArrowLongRight != null) {
            return _ArrowLongRight!!
        }
        _ArrowLongRight = ImageVector.Builder(
            name = "ArrowLongRight",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 10f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, -0.75f)
                horizontalLineToRelative(12.59f)
                lineToRelative(-2.1f, -1.95f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.02f, -1.1f)
                lineToRelative(3.5f, 3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.1f)
                lineToRelative(-3.5f, 3.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.02f, -1.1f)
                lineToRelative(2.1f, -1.95f)
                horizontalLineTo(2.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 2f, 10f)
                close()
            }
        }.build()
        return _ArrowLongRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLongRight: ImageVector? = null

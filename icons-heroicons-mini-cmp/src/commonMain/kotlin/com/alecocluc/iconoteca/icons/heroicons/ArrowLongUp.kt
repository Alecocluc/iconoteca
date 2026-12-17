package com.alecocluc.iconoteca.icons.heroicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Heroicons.Mini.ArrowLongUp: ImageVector
    get() {
        if (_ArrowLongUp != null) {
            return _ArrowLongUp!!
        }
        _ArrowLongUp = ImageVector.Builder(
            name = "ArrowLongUp",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 18f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(4.66f)
                lineTo(7.3f, 6.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.1f, -1.02f)
                lineToRelative(3.25f, -3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.1f, 0f)
                lineToRelative(3.25f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.1f, 1.02f)
                lineToRelative(-1.95f, -2.1f)
                verticalLineToRelative(12.59f)
                arcTo(0.75f, 0.75f, 0f, false, true, 10f, 18f)
                close()
            }
        }.build()
        return _ArrowLongUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLongUp: ImageVector? = null

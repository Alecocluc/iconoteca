package com.alecocluc.iconoteca.icons.heroicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Heroicons.Mini.ArrowLongDown: ImageVector
    get() {
        if (_ArrowLongDown != null) {
            return _ArrowLongDown!!
        }
        _ArrowLongDown = ImageVector.Builder(
            name = "ArrowLongDown",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, 0.75f)
                verticalLineToRelative(12.59f)
                lineToRelative(1.95f, -2.1f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.1f, 1.02f)
                lineToRelative(-3.25f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.1f, 0f)
                lineToRelative(-3.25f, -3.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.1f, -1.02f)
                lineToRelative(1.95f, 2.1f)
                verticalLineTo(2.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 10f, 2f)
                close()
            }
        }.build()
        return _ArrowLongDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowLongDown: ImageVector? = null

package com.alecocluc.iconoteca.icons.heroicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Heroicons.Micro.ArrowTurnLeftDown: ImageVector
    get() {
        if (_ArrowTurnLeftDown != null) {
            return _ArrowTurnLeftDown!!
        }
        _ArrowTurnLeftDown = ImageVector.Builder(
            name = "ArrowTurnLeftDown",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.47f, 2.22f)
                arcTo(0.75f, 0.75f, 0f, false, true, 6f, 2f)
                horizontalLineToRelative(7.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-6.5f)
                verticalLineToRelative(7.94f)
                lineToRelative(0.97f, -0.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 1.06f)
                lineToRelative(-2.25f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 0f)
                lineToRelative(-2.25f, -2.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(0.97f, 0.97f)
                verticalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.22f, -0.53f)
                close()
            }
        }.build()
        return _ArrowTurnLeftDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowTurnLeftDown: ImageVector? = null

package com.alecocluc.iconoteca.icons.heroicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Heroicons.Micro.BarsArrowDown: ImageVector
    get() {
        if (_BarsArrowDown != null) {
            return _BarsArrowDown!!
        }
        _BarsArrowDown = ImageVector.Builder(
            name = "BarsArrowDown",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 2.75f)
                arcTo(0.75f, 0.75f, 0f, false, true, 2.75f, 2f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-9.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 2f, 2.75f)
                close()
                moveTo(2f, 6.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, -0.75f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-5.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 2f, 6.25f)
                close()
                moveToRelative(0f, 3.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 2.75f, 9f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.5f)
                arcTo(0.75f, 0.75f, 0f, false, true, 2f, 9.75f)
                close()
                moveTo(14.78f, 11.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.06f)
                lineToRelative(-2.25f, 2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 0f)
                lineToRelative(-2.25f, -2.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(0.97f, 0.97f)
                verticalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(5.69f)
                lineToRelative(0.97f, -0.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 0f)
                close()
            }
        }.build()
        return _BarsArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _BarsArrowDown: ImageVector? = null

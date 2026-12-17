package com.alecocluc.iconoteca.icons.heroicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Heroicons.Mini.CloudArrowDown: ImageVector
    get() {
        if (_CloudArrowDown != null) {
            return _CloudArrowDown!!
        }
        _CloudArrowDown = ImageVector.Builder(
            name = "CloudArrowDown",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 17f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -1.44f, -8.765f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 8.302f, -3.046f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 4.504f, 4.272f)
                arcTo(4f, 4f, 0f, false, true, 15f, 17f)
                horizontalLineTo(5.5f)
                close()
                moveToRelative(5.25f, -9.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(4.59f)
                lineToRelative(-1.95f, -2.1f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.1f, 1.02f)
                lineToRelative(3.25f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.1f, 0f)
                lineToRelative(3.25f, -3.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.1f, -1.02f)
                lineToRelative(-1.95f, 2.1f)
                verticalLineTo(7.75f)
                close()
            }
        }.build()
        return _CloudArrowDown!!
    }

@Suppress("ObjectPropertyName")
private var _CloudArrowDown: ImageVector? = null

package com.alecocluc.iconoteca.icons.heroicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Heroicons.Solid.MagnifyingGlassPlus: ImageVector
    get() {
        if (_MagnifyingGlassPlus != null) {
            return _MagnifyingGlassPlus!!
        }
        _MagnifyingGlassPlus = ImageVector.Builder(
            name = "MagnifyingGlassPlus",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 3.75f)
                arcToRelative(6.75f, 6.75f, 0f, true, false, 0f, 13.5f)
                arcToRelative(6.75f, 6.75f, 0f, false, false, 0f, -13.5f)
                close()
                moveTo(2.25f, 10.5f)
                arcToRelative(8.25f, 8.25f, 0f, true, true, 14.59f, 5.28f)
                lineToRelative(4.69f, 4.69f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-4.69f, -4.69f)
                arcTo(8.25f, 8.25f, 0f, false, true, 2.25f, 10.5f)
                close()
                moveToRelative(8.25f, -3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, 0.75f)
                verticalLineToRelative(2.25f)
                horizontalLineToRelative(2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.25f)
                verticalLineToRelative(2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-2.25f)
                horizontalLineTo(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.25f)
                verticalLineTo(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _MagnifyingGlassPlus!!
    }

@Suppress("ObjectPropertyName")
private var _MagnifyingGlassPlus: ImageVector? = null

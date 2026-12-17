package com.alecocluc.iconoteca.icons.heroicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Heroicons.Micro.NoSymbol: ImageVector
    get() {
        if (_NoSymbol != null) {
            return _NoSymbol!!
        }
        _NoSymbol = ImageVector.Builder(
            name = "NoSymbol",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.05f, 3.05f)
                arcToRelative(7f, 7f, 0f, true, true, 9.9f, 9.9f)
                arcToRelative(7f, 7f, 0f, false, true, -9.9f, -9.9f)
                close()
                moveToRelative(1.627f, 0.566f)
                lineToRelative(7.707f, 7.707f)
                arcToRelative(5.501f, 5.501f, 0f, false, false, -7.707f, -7.707f)
                close()
                moveToRelative(6.646f, 8.768f)
                lineTo(3.616f, 4.677f)
                arcToRelative(5.501f, 5.501f, 0f, false, false, 7.707f, 7.707f)
                close()
            }
        }.build()
        return _NoSymbol!!
    }

@Suppress("ObjectPropertyName")
private var _NoSymbol: ImageVector? = null

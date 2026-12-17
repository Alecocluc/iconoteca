package com.alecocluc.iconoteca.icons.heroicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Heroicons.Solid.ChevronDoubleDown: ImageVector
    get() {
        if (_ChevronDoubleDown != null) {
            return _ChevronDoubleDown!!
        }
        _ChevronDoubleDown = ImageVector.Builder(
            name = "ChevronDoubleDown",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.47f, 13.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 0f)
                lineToRelative(7.5f, -7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineTo(12f, 11.69f)
                lineTo(5.03f, 4.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(7.5f, 7.5f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.47f, 19.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 0f)
                lineToRelative(7.5f, -7.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineTo(12f, 17.69f)
                lineToRelative(-6.97f, -6.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(7.5f, 7.5f)
                close()
            }
        }.build()
        return _ChevronDoubleDown!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronDoubleDown: ImageVector? = null

package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Outline.ChevronCompactDown: ImageVector
    get() {
        if (_ChevronCompactDown != null) {
            return _ChevronCompactDown!!
        }
        _ChevronCompactDown = ImageVector.Builder(
            name = "ChevronCompactDown",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.553f, 6.776f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.67f, -0.223f)
                lineTo(8f, 9.44f)
                lineToRelative(5.776f, -2.888f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.448f, 0.894f)
                lineToRelative(-6f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.448f, 0f)
                lineToRelative(-6f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.223f, -0.67f)
            }
        }.build()
        return _ChevronCompactDown!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronCompactDown: ImageVector? = null

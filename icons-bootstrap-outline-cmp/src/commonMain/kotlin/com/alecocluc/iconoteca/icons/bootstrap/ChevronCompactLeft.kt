package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Outline.ChevronCompactLeft: ImageVector
    get() {
        if (_ChevronCompactLeft != null) {
            return _ChevronCompactLeft!!
        }
        _ChevronCompactLeft = ImageVector.Builder(
            name = "ChevronCompactLeft",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.224f, 1.553f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.223f, 0.67f)
                lineTo(6.56f, 8f)
                lineToRelative(2.888f, 5.776f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.894f, 0.448f)
                lineToRelative(-3f, -6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.448f)
                lineToRelative(3f, -6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.67f, -0.223f)
            }
        }.build()
        return _ChevronCompactLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronCompactLeft: ImageVector? = null

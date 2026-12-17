package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Outline.Arrow90degDown: ImageVector
    get() {
        if (_Arrow90degDown != null) {
            return _Arrow90degDown!!
        }
        _Arrow90degDown = ImageVector.Builder(
            name = "Arrow90degDown",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.854f, 14.854f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.708f, 0f)
                lineToRelative(-4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.708f, -0.708f)
                lineTo(4f, 13.293f)
                verticalLineTo(3.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 1f)
                horizontalLineToRelative(8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-8f)
                arcTo(1.5f, 1.5f, 0f, false, false, 5f, 3.5f)
                verticalLineToRelative(9.793f)
                lineToRelative(3.146f, -3.147f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.708f, 0.708f)
                close()
            }
        }.build()
        return _Arrow90degDown!!
    }

@Suppress("ObjectPropertyName")
private var _Arrow90degDown: ImageVector? = null

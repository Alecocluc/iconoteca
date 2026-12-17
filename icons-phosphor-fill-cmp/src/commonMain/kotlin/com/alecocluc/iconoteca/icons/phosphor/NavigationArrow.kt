package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.NavigationArrow: ImageVector
    get() {
        if (_NavigationArrow != null) {
            return _NavigationArrow!!
        }
        _NavigationArrow = ImageVector.Builder(
            name = "NavigationArrow",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 113.58f)
                arcToRelative(15.76f, 15.76f, 0f, false, true, -11.29f, 15f)
                lineToRelative(-76.56f, 23.56f)
                lineToRelative(-23.56f, 76.56f)
                arcToRelative(15.77f, 15.77f, 0f, false, true, -15f, 11.29f)
                horizontalLineToRelative(-0.3f)
                arcToRelative(15.77f, 15.77f, 0f, false, true, -15.07f, -10.67f)
                lineTo(33f, 53.41f)
                arcToRelative(1f, 1f, 0f, false, true, -0.05f, -0.16f)
                arcTo(16f, 16f, 0f, false, true, 53.25f, 32.9f)
                lineToRelative(0.16f, 0.05f)
                lineTo(229.33f, 98.21f)
                arcTo(15.78f, 15.78f, 0f, false, true, 240f, 113.58f)
                close()
            }
        }.build()
        return _NavigationArrow!!
    }

@Suppress("ObjectPropertyName")
private var _NavigationArrow: ImageVector? = null

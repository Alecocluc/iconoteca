package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.NavigationArrow: ImageVector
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
                moveTo(228f, 102f)
                lineTo(51.93f, 36.67f)
                arcTo(12f, 12f, 0f, false, false, 36.69f, 52f)
                lineTo(102f, 228f)
                arcToRelative(11.81f, 11.81f, 0f, false, false, 11.31f, 8f)
                horizontalLineToRelative(0.22f)
                arcToRelative(11.82f, 11.82f, 0f, false, false, 11.26f, -8.47f)
                lineTo(148.32f, 151f)
                arcToRelative(4f, 4f, 0f, false, true, 2.65f, -2.65f)
                lineToRelative(76.56f, -23.55f)
                arcTo(12f, 12f, 0f, false, false, 228f, 102f)
                close()
                moveToRelative(-2.83f, 15.13f)
                lineToRelative(-76.57f, 23.56f)
                arcToRelative(12f, 12f, 0f, false, false, -7.94f, 7.94f)
                lineToRelative(-23.55f, 76.56f)
                arcToRelative(3.89f, 3.89f, 0f, false, true, -3.76f, 2.82f)
                arcToRelative(3.93f, 3.93f, 0f, false, true, -3.85f, -2.69f)
                lineToRelative(0f, -0.08f)
                lineTo(44.22f, 49.32f)
                arcToRelative(3.93f, 3.93f, 0f, false, true, 1f, -4.14f)
                arcTo(4f, 4f, 0f, false, true, 48f, 44f)
                arcToRelative(3.86f, 3.86f, 0f, false, true, 1.25f, 0.21f)
                lineToRelative(176.08f, 65.32f)
                arcToRelative(4f, 4f, 0f, false, true, -0.13f, 7.6f)
                close()
            }
        }.build()
        return _NavigationArrow!!
    }

@Suppress("ObjectPropertyName")
private var _NavigationArrow: ImageVector? = null

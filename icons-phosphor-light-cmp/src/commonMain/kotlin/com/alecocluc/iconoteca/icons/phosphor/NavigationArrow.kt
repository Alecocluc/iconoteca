package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.NavigationArrow: ImageVector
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
                moveTo(228.65f, 100.1f)
                lineTo(52.72f, 34.83f)
                lineToRelative(-0.13f, 0f)
                arcTo(14f, 14f, 0f, false, false, 34.78f, 52.59f)
                reflectiveCurveToRelative(0f, 0.09f, 0f, 0.13f)
                lineTo(100.1f, 228.65f)
                arcTo(13.77f, 13.77f, 0f, false, false, 113.28f, 238f)
                horizontalLineToRelative(0.26f)
                arcToRelative(13.8f, 13.8f, 0f, false, false, 13.14f, -9.88f)
                lineToRelative(23.56f, -76.56f)
                arcToRelative(2f, 2f, 0f, false, true, 1.32f, -1.32f)
                lineToRelative(76.56f, -23.56f)
                arcToRelative(14f, 14f, 0f, false, false, 0.53f, -26.58f)
                close()
                moveToRelative(-4.06f, 15.11f)
                lineTo(148f, 138.77f)
                arcToRelative(14f, 14f, 0f, false, false, -9.26f, 9.26f)
                lineToRelative(-23.56f, 76.56f)
                arcToRelative(1.86f, 1.86f, 0f, false, true, -1.88f, 1.41f)
                arcToRelative(1.82f, 1.82f, 0f, false, true, -1.92f, -1.35f)
                arcToRelative(0.61f, 0.61f, 0f, false, false, 0f, -0.12f)
                lineTo(46.11f, 48.62f)
                arcToRelative(2f, 2f, 0f, false, true, 2.51f, -2.51f)
                lineToRelative(175.91f, 65.26f)
                lineToRelative(0.12f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -0.06f, 3.8f)
                close()
            }
        }.build()
        return _NavigationArrow!!
    }

@Suppress("ObjectPropertyName")
private var _NavigationArrow: ImageVector? = null

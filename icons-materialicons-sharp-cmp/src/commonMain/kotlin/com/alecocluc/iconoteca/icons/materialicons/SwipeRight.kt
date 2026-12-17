package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.SwipeRight: ImageVector
    get() {
        if (_SwipeRight != null) {
            return _SwipeRight!!
        }
        _SwipeRight = ImageVector.Builder(
            name = "SwipeRight",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.18f, 15.4f)
                lineTo(19.1f, 23f)
                horizontalLineToRelative(-9f)
                lineTo(5f, 17.62f)
                lineToRelative(1.22f, -1.23f)
                lineToRelative(3.78f, 0.85f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(1.38f)
                lineToRelative(5.8f, 2.9f)
                close()
                moveToRelative(-0.27f, -9.9f)
                horizontalLineTo(17f)
                verticalLineTo(7f)
                horizontalLineToRelative(5f)
                verticalLineTo(2f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(2.02f)
                arcTo(13.413f, 13.413f, 0f, false, false, 12f, 1f)
                curveTo(6.51f, 1f, 2.73f, 4.12f, 2f, 7f)
                horizontalLineToRelative(1.57f)
                curveTo(4.33f, 5.02f, 7.26f, 2.5f, 12f, 2.5f)
                curveToRelative(3.03f, 0f, 5.79f, 1.14f, 7.91f, 3f)
                close()
            }
        }.build()
        return _SwipeRight!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeRight: ImageVector? = null

package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.SwipeLeft: ImageVector
    get() {
        if (_SwipeLeft != null) {
            return _SwipeLeft!!
        }
        _SwipeLeft = ImageVector.Builder(
            name = "SwipeLeft",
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
                moveTo(12f, 2.5f)
                curveToRelative(4.74f, 0f, 7.67f, 2.52f, 8.43f, 4.5f)
                horizontalLineTo(22f)
                curveToRelative(-0.73f, -2.88f, -4.51f, -6f, -10f, -6f)
                curveToRelative(-3.22f, 0f, -6.18f, 1.13f, -8.5f, 3.02f)
                verticalLineTo(2f)
                horizontalLineTo(2f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                verticalLineTo(5.5f)
                horizontalLineTo(4.09f)
                curveToRelative(2.12f, -1.86f, 4.88f, -3f, 7.91f, -3f)
                close()
            }
        }.build()
        return _SwipeLeft!!
    }

@Suppress("ObjectPropertyName")
private var _SwipeLeft: ImageVector? = null

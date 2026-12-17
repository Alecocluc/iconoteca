package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.Dining: ImageVector
    get() {
        if (_Dining != null) {
            return _Dining!!
        }
        _Dining = ImageVector.Builder(
            name = "Dining",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.75f, 6f)
                curveToRelative(-1.37f, 0f, -2.5f, 1.52f, -2.5f, 3.4f)
                curveToRelative(0f, 1.48f, 0.7f, 2.71f, 1.67f, 3.18f)
                lineToRelative(0.08f, 0.04f)
                verticalLineTo(19f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-6.38f)
                lineToRelative(0.08f, -0.03f)
                curveToRelative(0.97f, -0.47f, 1.67f, -1.7f, 1.67f, -3.18f)
                curveToRelative(0f, -1.88f, -1.12f, -3.41f, -2.5f, -3.41f)
                moveTo(10.5f, 6f)
                curveToRelative(-0.27f, 0f, -0.5f, 0.22f, -0.5f, 0.5f)
                verticalLineTo(9f)
                horizontalLineToRelative(-0.75f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f)
                reflectiveCurveToRelative(-0.5f, 0.22f, -0.5f, 0.5f)
                verticalLineTo(9f)
                horizontalLineTo(7.5f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f)
                reflectiveCurveToRelative(-0.5f, 0.22f, -0.5f, 0.5f)
                verticalLineToRelative(3.8f)
                curveToRelative(0f, 0.93f, 0.64f, 1.71f, 1.5f, 1.93f)
                verticalLineTo(19f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-6.77f)
                curveToRelative(0.86f, -0.22f, 1.5f, -1f, 1.5f, -1.93f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.28f, -0.22f, -0.5f, -0.5f, -0.5f)
                close()
                moveTo(20f, 4f)
                horizontalLineTo(4f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(16f)
                verticalLineTo(4f)
                moveToRelative(0f, -2f)
                curveToRelative(1.1f, 0f, 2f, 0.9f, 2f, 2f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 1.1f, -0.9f, 2f, -2f, 2f)
                horizontalLineTo(4f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(16f)
                close()
            }
        }.build()
        return _Dining!!
    }

@Suppress("ObjectPropertyName")
private var _Dining: ImageVector? = null

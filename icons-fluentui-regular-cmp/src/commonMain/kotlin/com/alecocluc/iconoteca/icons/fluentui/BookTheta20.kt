package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookTheta20: ImageVector
    get() {
        if (_BookTheta20 != null) {
            return _BookTheta20!!
        }
        _BookTheta20 = ImageVector.Builder(
            name = "BookTheta20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 4f)
                verticalLineToRelative(12f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
                moveToRelative(10f, -1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(11f)
                horizontalLineTo(5f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(8f)
                close()
                moveTo(7f, 9f)
                curveToRelative(0f, -1.06f, 0.3f, -2.04f, 0.83f, -2.77f)
                arcTo(2.7f, 2.7f, 0f, false, true, 10f, 5f)
                curveToRelative(0.9f, 0f, 1.66f, 0.5f, 2.17f, 1.23f)
                curveToRelative(0.52f, 0.73f, 0.83f, 1.71f, 0.83f, 2.77f)
                reflectiveCurveToRelative(-0.3f, 2.04f, -0.83f, 2.77f)
                arcTo(2.7f, 2.7f, 0f, false, true, 10f, 13f)
                curveToRelative(-0.9f, 0f, -1.66f, -0.5f, -2.17f, -1.23f)
                arcTo(4.79f, 4.79f, 0f, false, true, 7f, 9f)
                close()
                moveToRelative(4.97f, 0.5f)
                horizontalLineTo(8.03f)
                curveToRelative(0.07f, 0.67f, 0.3f, 1.25f, 0.6f, 1.68f)
                curveToRelative(0.4f, 0.54f, 0.88f, 0.82f, 1.37f, 0.82f)
                curveToRelative(0.49f, 0f, 0.97f, -0.28f, 1.36f, -0.82f)
                curveToRelative(0.31f, -0.43f, 0.54f, -1.01f, 0.61f, -1.68f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(3.62f, 3.62f, 0f, false, false, -0.6f, -1.68f)
                curveTo(10.96f, 6.28f, 10.48f, 6f, 10f, 6f)
                curveToRelative(-0.49f, 0f, -0.97f, 0.28f, -1.36f, 0.82f)
                arcToRelative(3.62f, 3.62f, 0f, false, false, -0.61f, 1.68f)
                horizontalLineToRelative(3.94f)
                close()
            }
        }.build()
        return _BookTheta20!!
    }

@Suppress("ObjectPropertyName")
private var _BookTheta20: ImageVector? = null

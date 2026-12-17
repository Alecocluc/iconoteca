package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RotateRight20: ImageVector
    get() {
        if (_RotateRight20 != null) {
            return _RotateRight20!!
        }
        _RotateRight20 = ImageVector.Builder(
            name = "RotateRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.61f, 12f)
                curveToRelative(0.3f, 0f, 0.54f, -0.23f, 0.54f, -0.52f)
                arcToRelative(0.53f, 0.53f, 0f, false, false, -0.54f, -0.52f)
                horizontalLineToRelative(-0.35f)
                curveToRelative(-1.77f, 0f, -3.2f, -1.08f, -3.2f, -2.42f)
                curveToRelative(0f, -1.3f, 1.35f, -2.36f, 3.04f, -2.42f)
                horizontalLineToRelative(5.08f)
                lineTo(10.96f, 7.3f)
                curveToRelative(-0.2f, 0.2f, -0.2f, 0.53f, 0f, 0.73f)
                curveToRelative(0.2f, 0.18f, 0.49f, 0.2f, 0.7f, 0.05f)
                lineToRelative(0.06f, -0.05f)
                lineToRelative(2.12f, -2.08f)
                curveToRelative(0.21f, -0.2f, 0.21f, -0.53f, 0f, -0.73f)
                lineToRelative(-2.12f, -2.08f)
                lineToRelative(-0.06f, -0.05f)
                arcToRelative(0.54f, 0.54f, 0f, false, false, -0.7f, 0.05f)
                curveToRelative(-0.2f, 0.2f, -0.2f, 0.53f, 0f, 0.74f)
                lineToRelative(1.22f, 1.19f)
                horizontalLineTo(7.26f)
                curveTo(4.9f, 5.08f, 3f, 6.63f, 3f, 8.54f)
                reflectiveCurveTo(4.9f, 12f, 7.26f, 12f)
                horizontalLineToRelative(0.35f)
                close()
                moveTo(16f, 10.41f)
                verticalLineTo(16f)
                horizontalLineTo(5.82f)
                lineTo(16f, 10.41f)
                close()
                moveToRelative(0.2f, 6.59f)
                curveToRelative(0.44f, 0f, 0.8f, -0.34f, 0.8f, -0.75f)
                verticalLineTo(9.38f)
                curveToRelative(0f, -0.21f, -0.18f, -0.38f, -0.4f, -0.38f)
                arcToRelative(0.41f, 0.41f, 0f, false, false, -0.2f, 0.05f)
                lineTo(3.2f, 16.3f)
                arcToRelative(0.37f, 0.37f, 0f, false, false, -0.15f, 0.51f)
                curveToRelative(0.07f, 0.12f, 0.2f, 0.19f, 0.35f, 0.19f)
                horizontalLineToRelative(12.8f)
                close()
            }
        }.build()
        return _RotateRight20!!
    }

@Suppress("ObjectPropertyName")
private var _RotateRight20: ImageVector? = null

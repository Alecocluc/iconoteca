package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.RotateLeft20: ImageVector
    get() {
        if (_RotateLeft20 != null) {
            return _RotateLeft20!!
        }
        _RotateLeft20 = ImageVector.Builder(
            name = "RotateLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.39f, 12f)
                arcToRelative(0.53f, 0.53f, 0f, false, true, -0.54f, -0.52f)
                curveToRelative(0f, -0.29f, 0.24f, -0.52f, 0.54f, -0.52f)
                horizontalLineToRelative(0.35f)
                curveToRelative(1.77f, 0f, 3.2f, -1.08f, 3.2f, -2.42f)
                curveToRelative(0f, -1.3f, -1.35f, -2.36f, -3.04f, -2.42f)
                horizontalLineTo(7.82f)
                lineTo(9.04f, 7.3f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.53f, 0f, 0.73f)
                arcToRelative(0.54f, 0.54f, 0f, false, true, -0.7f, 0.05f)
                lineToRelative(-0.06f, -0.05f)
                lineToRelative(-2.12f, -2.08f)
                arcToRelative(0.51f, 0.51f, 0f, false, true, 0f, -0.73f)
                lineToRelative(2.12f, -2.08f)
                lineToRelative(0.06f, -0.05f)
                curveToRelative(0.21f, -0.15f, 0.5f, -0.13f, 0.7f, 0.05f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.53f, 0f, 0.74f)
                lineTo(7.82f, 5.08f)
                horizontalLineToRelative(4.92f)
                curveTo(15.1f, 5.08f, 17f, 6.63f, 17f, 8.54f)
                reflectiveCurveTo(15.1f, 12f, 12.74f, 12f)
                horizontalLineToRelative(-0.35f)
                close()
                moveTo(4f, 10.41f)
                verticalLineTo(16f)
                horizontalLineToRelative(10.18f)
                lineTo(4f, 10.41f)
                close()
                moveTo(3.8f, 17f)
                arcToRelative(0.77f, 0.77f, 0f, false, true, -0.8f, -0.75f)
                verticalLineTo(9.38f)
                curveToRelative(0f, -0.21f, 0.18f, -0.38f, 0.4f, -0.38f)
                curveToRelative(0.07f, 0f, 0.14f, 0.02f, 0.2f, 0.05f)
                lineToRelative(13.2f, 7.25f)
                curveToRelative(0.2f, 0.1f, 0.26f, 0.33f, 0.15f, 0.51f)
                arcToRelative(0.4f, 0.4f, 0f, false, true, -0.35f, 0.19f)
                horizontalLineTo(3.8f)
                close()
            }
        }.build()
        return _RotateLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _RotateLeft20: ImageVector? = null

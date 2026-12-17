package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RotateLeft20: ImageVector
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
                moveToRelative(-9f, -3f)
                curveToRelative(-0.21f, 0f, -0.39f, 0.17f, -0.39f, 0.38f)
                verticalLineToRelative(6.87f)
                curveToRelative(0f, 0.41f, 0.36f, 0.75f, 0.8f, 0.75f)
                horizontalLineToRelative(12.8f)
                arcToRelative(0.4f, 0.4f, 0f, false, false, 0.35f, -0.19f)
                arcToRelative(0.37f, 0.37f, 0f, false, false, -0.15f, -0.51f)
                lineTo(3.6f, 9.05f)
                arcTo(0.41f, 0.41f, 0f, false, false, 3.4f, 9f)
                close()
            }
        }.build()
        return _RotateLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _RotateLeft20: ImageVector? = null

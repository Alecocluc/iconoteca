package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.EyeOff16: ImageVector
    get() {
        if (_EyeOff16 != null) {
            return _EyeOff16!!
        }
        _EyeOff16 = ImageVector.Builder(
            name = "EyeOff16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(10.12f, 10.83f)
                lineToRelative(4.03f, 4.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-13f, -13f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(3.23f, 3.23f)
                arcToRelative(6.7f, 6.7f, 0f, false, false, -2.3f, 3.08f)
                lineToRelative(-0.05f, 0.15f)
                lineToRelative(-0.01f, 0.06f)
                reflectiveCurveToRelative(-0.08f, 0.5f, 0.35f, 0.61f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.61f, -0.35f)
                lineTo(3f, 8.6f)
                arcToRelative(3.02f, 3.02f, 0f, false, true, 0.2f, -0.52f)
                curveToRelative(0.16f, -0.34f, 0.4f, -0.8f, 0.78f, -1.26f)
                curveToRelative(0.3f, -0.36f, 0.66f, -0.72f, 1.13f, -1.02f)
                lineToRelative(1.57f, 1.58f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 3.45f, 3.45f)
                close()
                moveToRelative(-0.74f, -0.74f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -1.97f, -1.97f)
                lineToRelative(1.97f, 1.97f)
                close()
                moveToRelative(-3.06f, -5.9f)
                lineToRelative(0.85f, 0.86f)
                curveTo(7.43f, 5.02f, 7.71f, 5f, 8f, 5f)
                curveToRelative(2.04f, 0f, 3.29f, 0.91f, 4.03f, 1.82f)
                arcTo(5.7f, 5.7f, 0f, false, true, 13f, 8.6f)
                verticalLineToRelative(0.02f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.97f, -0.25f)
                verticalLineToRelative(-0.02f)
                arcToRelative(2.3f, 2.3f, 0f, false, false, -0.06f, -0.18f)
                arcToRelative(6.7f, 6.7f, 0f, false, false, -1.12f, -1.98f)
                arcTo(5.95f, 5.95f, 0f, false, false, 8f, 4f)
                arcToRelative(6.9f, 6.9f, 0f, false, false, -1.68f, 0.2f)
                close()
            }
        }.build()
        return _EyeOff16!!
    }

@Suppress("ObjectPropertyName")
private var _EyeOff16: ImageVector? = null

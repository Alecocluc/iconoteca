package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.HatGraduation48: ImageVector
    get() {
        if (_HatGraduation48 != null) {
            return _HatGraduation48!!
        }
        _HatGraduation48 = ImageVector.Builder(
            name = "HatGraduation48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.59f, 7.01f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, 6.82f, 0f)
                lineToRelative(16.02f, 10.44f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, 2.1f)
                lineTo(27.41f, 29.99f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, -6.82f, 0f)
                lineTo(6.5f, 20.8f)
                verticalLineToRelative(10.94f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.5f, 0f)
                verticalLineTo(18.5f)
                curveToRelative(0f, -0.45f, 0.24f, -0.85f, 0.6f, -1.07f)
                lineTo(20.6f, 7f)
                close()
                moveTo(11f, 35.75f)
                verticalLineToRelative(-9.62f)
                lineToRelative(8.5f, 5.53f)
                arcToRelative(8.25f, 8.25f, 0f, false, false, 9f, 0f)
                lineToRelative(8.5f, -5.53f)
                verticalLineToRelative(9.86f)
                curveToRelative(-0.02f, 0.32f, -0.15f, 0.62f, -0.38f, 0.84f)
                arcTo(17.95f, 17.95f, 0f, false, true, 24f, 42f)
                curveToRelative(-4.92f, 0f, -9.38f, -1.97f, -12.62f, -5.17f)
                arcTo(1.25f, 1.25f, 0f, false, true, 11f, 36f)
                verticalLineToRelative(-0.24f)
                close()
            }
        }.build()
        return _HatGraduation48!!
    }

@Suppress("ObjectPropertyName")
private var _HatGraduation48: ImageVector? = null

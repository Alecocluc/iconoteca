package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HatGraduation48: ImageVector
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
                moveTo(21.95f, 9.1f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 4.1f, 0f)
                lineToRelative(14.41f, 9.4f)
                lineToRelative(-14.41f, 9.4f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -4.1f, 0f)
                lineTo(7.54f, 18.5f)
                lineToRelative(14.41f, -9.4f)
                close()
                moveToRelative(5.46f, -2.09f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, -6.82f, 0f)
                lineTo(4.6f, 17.43f)
                curveToRelative(-0.36f, 0.22f, -0.6f, 0.62f, -0.6f, 1.07f)
                verticalLineToRelative(13.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                verticalLineTo(20.81f)
                lineToRelative(4.5f, 2.93f)
                verticalLineToRelative(12.25f)
                curveToRelative(0.02f, 0.32f, 0.15f, 0.62f, 0.38f, 0.84f)
                curveTo(14.62f, 40.03f, 19.08f, 42f, 24f, 42f)
                curveToRelative(4.92f, 0f, 9.38f, -1.97f, 12.62f, -5.17f)
                curveToRelative(0.23f, -0.22f, 0.36f, -0.52f, 0.38f, -0.84f)
                verticalLineTo(23.74f)
                lineToRelative(6.43f, -4.2f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.09f)
                lineTo(27.41f, 7.01f)
                close()
                moveToRelative(7.09f, 18.36f)
                verticalLineTo(35.4f)
                arcTo(15.44f, 15.44f, 0f, false, true, 24f, 39.5f)
                curveToRelative(-4.05f, 0f, -7.74f, -1.55f, -10.5f, -4.1f)
                verticalLineTo(25.37f)
                lineToRelative(7.09f, 4.62f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, 6.82f, 0f)
                lineToRelative(7.09f, -4.62f)
                close()
            }
        }.build()
        return _HatGraduation48!!
    }

@Suppress("ObjectPropertyName")
private var _HatGraduation48: ImageVector? = null

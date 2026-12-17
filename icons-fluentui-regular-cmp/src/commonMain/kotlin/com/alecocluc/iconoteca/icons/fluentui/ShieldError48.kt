package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShieldError48: ImageVector
    get() {
        if (_ShieldError48 != null) {
            return _ShieldError48!!
        }
        _ShieldError48 = ImageVector.Builder(
            name = "ShieldError48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 32.25f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 0f, 3.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, 0f, -3.5f)
                close()
                moveTo(24f, 13f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(14.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -2.5f, 0f)
                verticalLineToRelative(-14.5f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
                moveToRelative(-0.87f, -8.65f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.73f, 0f)
                curveToRelative(2.76f, 2.64f, 6.69f, 4.08f, 10.04f, 4.84f)
                arcToRelative(35.67f, 35.67f, 0f, false, false, 5.86f, 0.81f)
                horizontalLineToRelative(0.02f)
                curveToRelative(0.68f, 0.02f, 1.22f, 0.57f, 1.22f, 1.25f)
                verticalLineTo(21f)
                curveToRelative(0f, 9.5f, -5.06f, 19.02f, -17.63f, 22.94f)
                curveToRelative(-0.24f, 0.08f, -0.5f, 0.08f, -0.74f, 0f)
                curveToRelative(-6.24f, -1.95f, -10.67f, -5.29f, -13.53f, -9.42f)
                arcTo(23.95f, 23.95f, 0f, false, true, 6f, 20.75f)
                verticalLineToRelative(-9.5f)
                curveToRelative(0f, -0.68f, 0.54f, -1.23f, 1.22f, -1.25f)
                horizontalLineToRelative(0.02f)
                arcToRelative(8.83f, 8.83f, 0f, false, false, 0.4f, -0.02f)
                lineToRelative(1.26f, -0.1f)
                curveToRelative(1.06f, -0.11f, 2.54f, -0.32f, 4.2f, -0.7f)
                curveToRelative(3.35f, -0.75f, 7.28f, -2.19f, 10.03f, -4.83f)
                close()
                moveTo(24f, 6.92f)
                curveToRelative(-3.14f, 2.6f, -7.13f, 3.97f, -10.35f, 4.7f)
                arcToRelative(38.15f, 38.15f, 0f, false, true, -5.15f, 0.8f)
                verticalLineToRelative(8.33f)
                curveToRelative(0f, 4.41f, 1.13f, 8.72f, 3.65f, 12.35f)
                curveToRelative(2.46f, 3.55f, 6.29f, 6.52f, 11.85f, 8.34f)
                curveTo(35.16f, 37.8f, 39.5f, 29.4f, 39.5f, 21f)
                verticalLineToRelative(-8.57f)
                lineToRelative(-0.65f, -0.07f)
                arcToRelative(38.16f, 38.16f, 0f, false, true, -4.5f, -0.73f)
                curveToRelative(-3.22f, -0.74f, -7.21f, -2.1f, -10.35f, -4.7f)
                close()
            }
        }.build()
        return _ShieldError48!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldError48: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonShield48: ImageVector
    get() {
        if (_PersonShield48 != null) {
            return _PersonShield48!!
        }
        _PersonShield48 = ImageVector.Builder(
            name = "PersonShield48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(34.5f, 24.16f)
                curveToRelative(0.3f, -0.21f, 0.7f, -0.21f, 1f, 0f)
                curveToRelative(0.75f, 0.57f, 1.51f, 1.05f, 2.28f, 1.46f)
                curveToRelative(0.92f, 0.5f, 1.84f, 0.88f, 2.78f, 1.15f)
                curveToRelative(1.19f, 0.35f, 2.4f, 0.53f, 3.6f, 0.53f)
                curveToRelative(0.47f, 0f, 0.84f, 0.37f, 0.84f, 0.82f)
                verticalLineToRelative(5.78f)
                curveToRelative(0f, 5.5f, -3.29f, 9.54f, -9.7f, 12.04f)
                arcToRelative(0.84f, 0.84f, 0f, false, true, -0.6f, 0f)
                curveToRelative(-2.91f, -1.13f, -5.17f, -2.58f, -6.78f, -4.34f)
                curveToRelative(-0.77f, -0.85f, -1.4f, -1.76f, -1.86f, -2.75f)
                arcTo(11.44f, 11.44f, 0f, false, true, 25f, 33.9f)
                verticalLineToRelative(-5.77f)
                curveToRelative(0f, -0.46f, 0.37f, -0.83f, 0.83f, -0.83f)
                curveToRelative(2.96f, 0f, 5.85f, -1.04f, 8.67f, -3.14f)
                close()
                moveTo(23f, 28.13f)
                verticalLineToRelative(2.38f)
                horizontalLineTo(10.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(33f)
                curveToRelative(0f, 2.74f, 1.36f, 4.8f, 3.72f, 6.25f)
                curveToRelative(2.4f, 1.46f, 5.85f, 2.25f, 9.78f, 2.25f)
                curveToRelative(1.1f, 0f, 2.16f, -0.07f, 3.18f, -0.19f)
                arcToRelative(12.96f, 12.96f, 0f, false, false, 1.86f, 2.25f)
                curveToRelative(-1.6f, 0.3f, -3.3f, 0.44f, -5.04f, 0.44f)
                curveToRelative(-4.21f, 0f, -8.15f, -0.84f, -11.08f, -2.62f)
                curveTo(7.94f, 39.57f, 6f, 36.76f, 6f, 33f)
                verticalLineToRelative(-0.75f)
                curveTo(6f, 29.9f, 7.9f, 28f, 10.25f, 28f)
                horizontalLineToRelative(12.76f)
                lineToRelative(-0.01f, 0.13f)
                close()
                moveTo(22f, 4f)
                arcToRelative(10f, 10f, 0f, true, true, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -20f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, 0f, -15f)
                close()
            }
        }.build()
        return _PersonShield48!!
    }

@Suppress("ObjectPropertyName")
private var _PersonShield48: ImageVector? = null

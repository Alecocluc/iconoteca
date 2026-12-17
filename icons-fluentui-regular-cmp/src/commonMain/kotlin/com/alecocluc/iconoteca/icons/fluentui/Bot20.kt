package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Bot20: ImageVector
    get() {
        if (_Bot20 != null) {
            return _Bot20!!
        }
        _Bot20 = ImageVector.Builder(
            name = "Bot20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 5.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(-5f, 1f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveToRelative(3.5f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(3f)
                horizontalLineToRelative(-3f)
                curveTo(5.67f, 3f, 5f, 3.67f, 5f, 4.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-0.5f)
                close()
                moveTo(6.5f, 4f)
                horizontalLineToRelative(7f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(3.75f, 14f)
                curveToRelative(2.62f, -0.04f, 4.2f, -0.6f, 5.12f, -1.44f)
                arcTo(3.52f, 3.52f, 0f, false, false, 16.5f, 14f)
                horizontalLineToRelative(0.01f)
                verticalLineToRelative(-0.69f)
                curveToRelative(0f, -1f, -0.81f, -1.8f, -1.8f, -1.8f)
                horizontalLineToRelative(-3.2f)
                verticalLineToRelative(-0.01f)
                horizontalLineTo(5.3f)
                curveToRelative(-0.99f, 0f, -1.8f, 0.81f, -1.8f, 1.81f)
                verticalLineToRelative(0.7f)
                curveToRelative(0.04f, 0.77f, 0.25f, 1.75f, 1.13f, 2.55f)
                curveToRelative(0.93f, 0.84f, 2.5f, 1.4f, 5.12f, 1.44f)
                horizontalLineToRelative(0.5f)
                close()
                moveToRelative(-4.94f, -5.5f)
                horizontalLineToRelative(9.38f)
                curveToRelative(0.45f, 0f, 0.81f, 0.37f, 0.81f, 0.81f)
                verticalLineToRelative(0.44f)
                curveToRelative(0f, 0.69f, -0.13f, 1.46f, -0.8f, 2.07f)
                curveTo(14f, 16.45f, 12.66f, 17f, 10f, 17f)
                reflectiveCurveToRelative(-4.01f, -0.55f, -4.7f, -1.18f)
                arcToRelative(2.63f, 2.63f, 0f, false, true, -0.8f, -2.07f)
                verticalLineToRelative(-0.44f)
                curveToRelative(0f, -0.44f, 0.36f, -0.8f, 0.8f, -0.8f)
                close()
            }
        }.build()
        return _Bot20!!
    }

@Suppress("ObjectPropertyName")
private var _Bot20: ImageVector? = null

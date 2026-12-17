package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LightbulbCheckmark24: ImageVector
    get() {
        if (_LightbulbCheckmark24 != null) {
            return _LightbulbCheckmark24!!
        }
        _LightbulbCheckmark24 = ImageVector.Builder(
            name = "LightbulbCheckmark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 6.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-2.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(16.5f, 7.79f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveTo(16.6f, 14.99f)
                arcToRelative(9.94f, 9.94f, 0f, false, false, 1.62f, -2.03f)
                arcToRelative(6.56f, 6.56f, 0f, false, true, -1.77f, -0.05f)
                arcToRelative(9.3f, 9.3f, 0f, false, true, -0.9f, 1.01f)
                lineToRelative(-0.13f, 0.13f)
                curveToRelative(-0.24f, 0.28f, -0.4f, 0.61f, -0.5f, 0.97f)
                lineTo(14.47f, 17f)
                horizontalLineTo(9.54f)
                lineToRelative(-0.46f, -1.98f)
                lineToRelative(-0.05f, -0.17f)
                curveToRelative(-0.1f, -0.35f, -0.3f, -0.67f, -0.57f, -0.93f)
                curveToRelative(-1.4f, -1.37f, -2.13f, -2.83f, -2.2f, -4.4f)
                lineToRelative(-0.01f, -0.27f)
                verticalLineToRelative(-0.22f)
                arcToRelative(5.75f, 5.75f, 0f, false, true, 5.48f, -5.52f)
                curveToRelative(0.28f, -0.54f, 0.63f, -1.03f, 1.04f, -1.47f)
                arcToRelative(7.25f, 7.25f, 0f, false, false, -8.02f, 6.97f)
                verticalLineToRelative(0.54f)
                curveToRelative(0.09f, 1.98f, 0.99f, 3.8f, 2.66f, 5.44f)
                curveToRelative(0.1f, 0.1f, 0.18f, 0.23f, 0.21f, 0.37f)
                lineToRelative(1.13f, 4.9f)
                lineToRelative(0.05f, 0.16f)
                curveToRelative(0.29f, 0.93f, 1.15f, 1.58f, 2.14f, 1.58f)
                horizontalLineToRelative(2.29f)
                curveToRelative(0.97f, -0.08f, 1.8f, -0.78f, 2.02f, -1.74f)
                lineToRelative(1.13f, -4.9f)
                lineToRelative(0.03f, -0.1f)
                curveToRelative(0.04f, -0.1f, 0.1f, -0.2f, 0.18f, -0.27f)
                close()
                moveToRelative(-2.47f, 3.51f)
                lineToRelative(-0.33f, 1.42f)
                lineToRelative(-0.03f, 0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.7f, 0.48f)
                horizontalLineToRelative(-2.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.63f, -0.58f)
                lineToRelative(-0.33f, -1.42f)
                horizontalLineToRelative(4.23f)
                close()
            }
        }.build()
        return _LightbulbCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbCheckmark24: ImageVector? = null

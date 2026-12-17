package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LightbulbPulse32: ImageVector
    get() {
        if (_LightbulbPulse32 != null) {
            return _LightbulbPulse32!!
        }
        _LightbulbPulse32 = ImageVector.Builder(
            name = "LightbulbPulse32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.39f, 16.5f)
                curveToRelative(0.37f, 0.55f, 0.8f, 1.05f, 1.3f, 1.49f)
                curveToRelative(0.57f, 0.5f, 1.07f, 1.18f, 1.26f, 2.03f)
                lineToRelative(0.7f, 2.98f)
                horizontalLineToRelative(6.7f)
                lineToRelative(0.7f, -2.98f)
                curveToRelative(0.19f, -0.85f, 0.69f, -1.53f, 1.26f, -2.03f)
                curveToRelative(0.5f, -0.44f, 0.93f, -0.94f, 1.3f, -1.49f)
                horizontalLineToRelative(2.32f)
                arcToRelative(10.03f, 10.03f, 0f, false, true, -2.3f, 2.98f)
                curveToRelative(-0.34f, 0.3f, -0.56f, 0.65f, -0.64f, 0.99f)
                lineToRelative(-1.57f, 6.82f)
                arcTo(3.5f, 3.5f, 0f, false, true, 17.01f, 30f)
                horizontalLineToRelative(-2.02f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.41f, -2.71f)
                lineTo(10f, 20.47f)
                curveToRelative(-0.07f, -0.34f, -0.3f, -0.68f, -0.64f, -0.99f)
                arcToRelative(10.03f, 10.03f, 0f, false, true, -2.3f, -2.98f)
                horizontalLineTo(9.4f)
                close()
                moveToRelative(4.14f, 10.34f)
                arcTo(1.5f, 1.5f, 0f, false, false, 14.99f, 28f)
                horizontalLineTo(17f)
                curveToRelative(0.7f, 0f, 1.3f, -0.48f, 1.46f, -1.16f)
                lineTo(18.9f, 25f)
                horizontalLineToRelative(-5.8f)
                lineToRelative(0.43f, 1.84f)
                close()
                moveTo(13.03f, 7f)
                arcToRelative(1f, 1f, 0f, false, true, 0.92f, 0.68f)
                lineToRelative(2.23f, 6.71f)
                lineToRelative(1.93f, -3.84f)
                lineToRelative(0.06f, -0.1f)
                arcToRelative(1f, 1f, 0f, false, true, 1.6f, -0.1f)
                lineToRelative(2.2f, 2.65f)
                horizontalLineToRelative(3.53f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, true, -0.77f, -0.36f)
                lineToRelative(-1.52f, -1.83f)
                lineToRelative(-2.32f, 4.64f)
                arcToRelative(1f, 1f, 0f, false, true, -1.84f, -0.13f)
                lineToRelative(-2.16f, -6.47f)
                lineToRelative(-1.47f, 3.53f)
                arcToRelative(1f, 1f, 0f, false, true, -0.92f, 0.62f)
                horizontalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(3.33f)
                lineToRelative(2.25f, -5.38f)
                lineToRelative(0.07f, -0.14f)
                arcToRelative(1f, 1f, 0f, false, true, 0.89f, -0.48f)
                close()
                moveTo(16f, 2f)
                arcToRelative(10f, 10f, 0f, false, true, 9.99f, 9.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(8f, 8f, 0f, false, false, -15.97f, 0f)
                horizontalLineToRelative(-2f)
                arcTo(10f, 10f, 0f, false, true, 16f, 2f)
                close()
            }
        }.build()
        return _LightbulbPulse32!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbPulse32: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.XboxController48: ImageVector
    get() {
        if (_XboxController48 != null) {
            return _XboxController48!!
        }
        _XboxController48 = ImageVector.Builder(
            name = "XboxController48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.55f, 11.02f)
                arcToRelative(5.14f, 5.14f, 0f, false, false, -3.3f, -0.42f)
                lineToRelative(-2.25f, 0.43f)
                arcToRelative(5.74f, 5.74f, 0f, false, false, -4.03f, 3.03f)
                curveToRelative(-2.74f, 5.39f, -4.8f, 9.78f, -5.6f, 13.51f)
                curveToRelative(-0.81f, 3.84f, -0.34f, 7.1f, 2.05f, 10.09f)
                curveToRelative(1.6f, 1.99f, 4.4f, 1.6f, 5.86f, -0.07f)
                lineToRelative(3.4f, -3.92f)
                arcTo(4.77f, 4.77f, 0f, false, true, 19.3f, 32f)
                horizontalLineToRelative(9.41f)
                curveToRelative(1.4f, 0f, 2.71f, 0.61f, 3.62f, 1.67f)
                lineToRelative(3.4f, 3.92f)
                curveToRelative(1.45f, 1.66f, 4.26f, 2.06f, 5.86f, 0.07f)
                curveToRelative(2.39f, -2.98f, 2.86f, -6.25f, 2.04f, -10.09f)
                curveToRelative(-0.8f, -3.73f, -2.86f, -8.12f, -5.59f, -13.5f)
                arcToRelative(5.74f, 5.74f, 0f, false, false, -4.03f, -3.04f)
                lineToRelative(-2.25f, -0.43f)
                arcToRelative(5.14f, 5.14f, 0f, false, false, -3.3f, 0.42f)
                lineToRelative(-0.63f, 0.33f)
                curveToRelative(-0.78f, 0.42f, -1.62f, 0.65f, -2.46f, 0.65f)
                horizontalLineToRelative(-2.74f)
                curveToRelative(-0.83f, 0f, -1.67f, -0.23f, -2.46f, -0.65f)
                curveToRelative(-0.2f, -0.12f, -0.42f, -0.23f, -0.62f, -0.33f)
                close()
                moveTo(24f, 21f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                close()
            }
        }.build()
        return _XboxController48!!
    }

@Suppress("ObjectPropertyName")
private var _XboxController48: ImageVector? = null

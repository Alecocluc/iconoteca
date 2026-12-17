package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.InfoShield20: ImageVector
    get() {
        if (_InfoShield20 != null) {
            return _InfoShield20!!
        }
        _InfoShield20 = ImageVector.Builder(
            name = "InfoShield20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 9f)
                arcToRelative(8f, 8f, 0f, true, false, -6.28f, 7.81f)
                arcToRelative(5.93f, 5.93f, 0f, false, true, -0.39f, -0.94f)
                arcToRelative(7f, 7f, 0f, true, true, 5.64f, -7.47f)
                curveToRelative(0.02f, 0f, 0.03f, 0.02f, 0.04f, 0.03f)
                arcToRelative(5.06f, 5.06f, 0f, false, false, 0.99f, 0.8f)
                verticalLineTo(9f)
                close()
                moveTo(9.05f, 5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                close()
                moveTo(9f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.41f)
                verticalLineToRelative(4.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0.1f)
                verticalLineTo(8f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(8f, 2.85f)
                arcToRelative(4.63f, 4.63f, 0f, false, true, -1f, -0.59f)
                curveToRelative(-0.24f, -0.18f, -0.48f, -0.4f, -0.72f, -0.64f)
                arcToRelative(0.39f, 0.39f, 0f, false, false, -0.56f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -3.32f, 1.55f)
                arcToRelative(0.4f, 0.4f, 0f, false, false, -0.4f, 0.41f)
                verticalLineToRelative(2.77f)
                curveToRelative(0.03f, 0.8f, 0.18f, 1.51f, 0.44f, 2.15f)
                arcTo(4.81f, 4.81f, 0f, false, false, 13f, 18f)
                curveToRelative(0.52f, 0.4f, 1.15f, 0.73f, 1.87f, 0.98f)
                curveToRelative(0.09f, 0.03f, 0.17f, 0.03f, 0.26f, 0f)
                curveToRelative(2.56f, -0.89f, 3.87f, -2.71f, 3.87f, -5.4f)
                verticalLineTo(11f)
                arcToRelative(0.4f, 0.4f, 0f, false, false, -0.4f, -0.33f)
                arcToRelative(4.24f, 4.24f, 0f, false, true, -1.6f, -0.32f)
                close()
            }
        }.build()
        return _InfoShield20!!
    }

@Suppress("ObjectPropertyName")
private var _InfoShield20: ImageVector? = null

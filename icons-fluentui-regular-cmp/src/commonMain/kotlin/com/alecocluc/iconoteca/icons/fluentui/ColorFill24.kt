package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ColorFill24: ImageVector
    get() {
        if (_ColorFill24 != null) {
            return _ColorFill24!!
        }
        _ColorFill24 = ImageVector.Builder(
            name = "ColorFill24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(1.27f)
                arcToRelative(2f, 2f, 0f, false, true, 1.24f, 0.57f)
                lineToRelative(3.53f, 3.54f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 2.83f)
                lineToRelative(-4.24f, 4.24f)
                arcToRelative(2f, 2f, 0f, false, true, -2.83f, 0f)
                lineToRelative(-3.54f, -3.54f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -2.82f)
                lineToRelative(4.25f, -4.25f)
                lineToRelative(0.09f, -0.08f)
                verticalLineTo(1.75f)
                close()
                moveToRelative(0f, 4.5f)
                verticalLineToRelative(-0.63f)
                lineToRelative(-2.89f, 2.9f)
                horizontalLineToRelative(8.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, -0.33f)
                lineToRelative(-3.54f, -3.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.17f, -0.11f)
                verticalLineToRelative(1.71f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                close()
                moveToRelative(-2.87f, 3.76f)
                lineToRelative(3.13f, 3.13f)
                curveToRelative(0.2f, 0.2f, 0.51f, 0.2f, 0.7f, 0f)
                lineTo(13.1f, 10f)
                horizontalLineTo(6.13f)
                close()
                moveTo(6.6f, 14f)
                horizontalLineTo(4.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 16.5f)
                verticalLineToRelative(3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 22f)
                horizontalLineToRelative(15f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-3f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.02f, -2.45f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -0.17f, 1.5f)
                curveToRelative(0.4f, 0.13f, 0.69f, 0.5f, 0.69f, 0.95f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-15f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3.83f)
                arcToRelative(3f, 3f, 0f, false, true, -0.84f, -0.6f)
                lineToRelative(-0.9f, -0.9f)
                close()
                moveToRelative(7.41f, 0.38f)
                curveToRelative(0f, -0.5f, 0.15f, -0.98f, 0.34f, -1.39f)
                curveToRelative(0.2f, -0.41f, 0.44f, -0.8f, 0.68f, -1.13f)
                curveToRelative(0.23f, -0.33f, 0.47f, -0.61f, 0.64f, -0.81f)
                lineToRelative(0.3f, -0.32f)
                lineToRelative(0.01f, -0.01f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(0.3f, 0.33f)
                arcTo(6.98f, 6.98f, 0f, false, true, 18.66f, 13f)
                curveToRelative(0.2f, 0.4f, 0.35f, 0.88f, 0.35f, 1.38f)
                curveToRelative(0f, 1.39f, -1.03f, 2.62f, -2.5f, 2.62f)
                reflectiveCurveTo(14f, 15.77f, 14f, 14.37f)
                close()
                moveToRelative(2.77f, -1.65f)
                arcToRelative(8.42f, 8.42f, 0f, false, false, -0.27f, -0.35f)
                arcToRelative(8.42f, 8.42f, 0f, false, false, -0.8f, 1.24f)
                curveToRelative(-0.14f, 0.3f, -0.2f, 0.56f, -0.2f, 0.76f)
                curveToRelative(0f, 0.69f, 0.48f, 1.12f, 1f, 1.12f)
                reflectiveCurveToRelative(1f, -0.43f, 1f, -1.13f)
                curveToRelative(0f, -0.19f, -0.06f, -0.44f, -0.2f, -0.75f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -0.53f, -0.89f)
                close()
            }
        }.build()
        return _ColorFill24!!
    }

@Suppress("ObjectPropertyName")
private var _ColorFill24: ImageVector? = null

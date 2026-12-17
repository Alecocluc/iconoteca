package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.EyeLines24: ImageVector
    get() {
        if (_EyeLines24 != null) {
            return _EyeLines24!!
        }
        _EyeLines24 = ImageVector.Builder(
            name = "EyeLines24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.39f, 7.06f)
                curveToRelative(0.3f, -0.37f, 0.63f, -0.72f, 1f, -1.06f)
                horizontalLineToRelative(6.6f)
                verticalLineTo(5f)
                horizontalLineTo(6.69f)
                arcTo(9.65f, 9.65f, 0f, false, true, 12f, 3.5f)
                curveToRelative(3.64f, 0f, 6.1f, 1.7f, 7.61f, 3.56f)
                curveToRelative(0.76f, 0.92f, 1.28f, 1.88f, 1.63f, 2.7f)
                curveToRelative(0.33f, 0.8f, 0.51f, 1.53f, 0.51f, 1.99f)
                curveToRelative(0f, 0.46f, -0.18f, 1.2f, -0.51f, 1.99f)
                curveToRelative(-0.35f, 0.82f, -0.87f, 1.78f, -1.63f, 2.7f)
                arcTo(9.51f, 9.51f, 0f, false, true, 12f, 20f)
                arcToRelative(9.65f, 9.65f, 0f, false, true, -5.32f, -1.5f)
                horizontalLineTo(12f)
                verticalLineToRelative(-1f)
                horizontalLineTo(5.38f)
                arcTo(10.2f, 10.2f, 0f, false, true, 4.04f, 16f)
                horizontalLineTo(12f)
                verticalLineToRelative(-0.75f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                verticalLineTo(7.5f)
                horizontalLineTo(4.04f)
                lineToRelative(0.35f, -0.44f)
                close()
                moveToRelative(6.3f, 1.44f)
                horizontalLineTo(3.4f)
                arcToRelative(10.8f, 10.8f, 0f, false, false, -0.72f, 1.5f)
                horizontalLineToRelative(6.3f)
                curveToRelative(0.39f, -0.67f, 1f, -1.2f, 1.73f, -1.5f)
                close()
                moveTo(8.6f, 11f)
                horizontalLineTo(2.34f)
                curveToRelative(-0.06f, 0.3f, -0.1f, 0.55f, -0.1f, 0.75f)
                curveToRelative(0f, 0.2f, 0.04f, 0.46f, 0.1f, 0.75f)
                horizontalLineToRelative(6.23f)
                arcToRelative(3.51f, 3.51f, 0f, false, true, 0f, -1.5f)
                close()
                moveToRelative(0.38f, 2.5f)
                horizontalLineToRelative(-6.3f)
                arcToRelative(9.7f, 9.7f, 0f, false, false, 0.72f, 1.5f)
                horizontalLineToRelative(7.3f)
                arcToRelative(3.51f, 3.51f, 0f, false, true, -1.72f, -1.5f)
                close()
            }
        }.build()
        return _EyeLines24!!
    }

@Suppress("ObjectPropertyName")
private var _EyeLines24: ImageVector? = null

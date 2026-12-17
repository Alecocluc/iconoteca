package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ColorBackgroundAccent24: ImageVector
    get() {
        if (_ColorBackgroundAccent24 != null) {
            return _ColorBackgroundAccent24!!
        }
        _ColorBackgroundAccent24 = ImageVector.Builder(
            name = "ColorBackgroundAccent24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 17.5f)
                verticalLineToRelative(-4.09f)
                lineToRelative(1.49f, 1.49f)
                arcToRelative(3f, 3f, 0f, false, false, 4.24f, 0f)
                lineToRelative(1.37f, -1.37f)
                curveToRelative(-0.06f, 0.27f, -0.1f, 0.55f, -0.1f, 0.85f)
                curveToRelative(0f, 1.85f, 1.4f, 3.62f, 3.5f, 3.62f)
                reflectiveCurveToRelative(3.5f, -1.77f, 3.5f, -3.63f)
                curveToRelative(0f, -0.69f, -0.21f, -1.32f, -0.43f, -1.8f)
                curveToRelative(-0.23f, -0.49f, -0.51f, -0.93f, -0.77f, -1.3f)
                curveToRelative(-0.27f, -0.36f, -0.52f, -0.67f, -0.72f, -0.88f)
                verticalLineToRelative(-0.01f)
                lineToRelative(-0.33f, -0.35f)
                lineToRelative(-0.01f, -0.02f)
                curveToRelative(-0.3f, -0.3f, -0.67f, -0.46f, -1.05f, -0.5f)
                arcToRelative(3f, 3f, 0f, false, false, -0.72f, -3.1f)
                lineTo(11.56f, 5f)
                horizontalLineToRelative(7.94f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-15f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 17.5f)
                close()
            }
        }.build()
        return _ColorBackgroundAccent24!!
    }

@Suppress("ObjectPropertyName")
private var _ColorBackgroundAccent24: ImageVector? = null

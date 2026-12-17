package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ColorBackgroundAccent20: ImageVector
    get() {
        if (_ColorBackgroundAccent20 != null) {
            return _ColorBackgroundAccent20!!
        }
        _ColorBackgroundAccent20 = ImageVector.Builder(
            name = "ColorBackgroundAccent20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(2.75f, 11.41f)
                lineToRelative(0.33f, 0.33f)
                arcToRelative(3f, 3f, 0f, false, false, 4.24f, 0f)
                lineToRelative(0.68f, -0.68f)
                curveToRelative(0.03f, 1.34f, 0.96f, 2.94f, 2.75f, 2.94f)
                curveToRelative(1.82f, 0f, 2.75f, -1.65f, 2.75f, -3f)
                curveToRelative(0f, -1.01f, -0.53f, -1.96f, -0.86f, -2.47f)
                curveToRelative(-0.2f, -0.3f, -0.38f, -0.55f, -0.52f, -0.72f)
                verticalLineTo(7.8f)
                lineToRelative(-0.24f, -0.29f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.85f, -0.49f)
                arcToRelative(3f, 3f, 0f, false, false, -0.8f, -2.27f)
                horizontalLineToRelative(5.28f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-11f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-2.09f)
                close()
            }
        }.build()
        return _ColorBackgroundAccent20!!
    }

@Suppress("ObjectPropertyName")
private var _ColorBackgroundAccent20: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WindowWrench48: ImageVector
    get() {
        if (_WindowWrench48 != null) {
            return _WindowWrench48!!
        }
        _WindowWrench48 = ImageVector.Builder(
            name = "WindowWrench48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.25f, 6f)
                arcTo(6.25f, 6.25f, 0f, false, false, 6f, 12.25f)
                verticalLineToRelative(23.5f)
                curveTo(6f, 39.2f, 8.8f, 42f, 12.25f, 42f)
                horizontalLineToRelative(9.77f)
                curveToRelative(0.08f, -0.88f, 0.37f, -1.74f, 0.87f, -2.5f)
                horizontalLineTo(12.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineTo(16.5f)
                horizontalLineToRelative(31f)
                verticalLineToRelative(5.61f)
                curveToRelative(0.27f, 0.04f, 0.54f, 0.1f, 0.8f, 0.16f)
                curveToRelative(0.87f, 0.2f, 1.43f, 0.75f, 1.7f, 1.4f)
                verticalLineTo(12.26f)
                curveTo(42f, 8.8f, 39.2f, 6f, 35.75f, 6f)
                horizontalLineToRelative(-23.5f)
                close()
                moveToRelative(17.72f, 38.97f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -4.94f, -4.94f)
                lineToRelative(5.4f, -5.42f)
                arcToRelative(7.99f, 7.99f, 0f, false, true, 9.42f, -10.4f)
                curveToRelative(0.35f, 0.09f, 0.46f, 0.53f, 0.2f, 0.79f)
                lineToRelative(-3.52f, 3.53f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 4.94f, 4.94f)
                lineTo(45f, 29.95f)
                curveToRelative(0.26f, -0.26f, 0.7f, -0.16f, 0.79f, 0.2f)
                arcToRelative(8.02f, 8.02f, 0f, false, true, -10.4f, 9.41f)
                lineToRelative(-5.42f, 5.41f)
                close()
            }
        }.build()
        return _WindowWrench48!!
    }

@Suppress("ObjectPropertyName")
private var _WindowWrench48: ImageVector? = null

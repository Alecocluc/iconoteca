package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.WindowWrench48: ImageVector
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
                moveTo(6f, 12.25f)
                curveTo(6f, 8.8f, 8.8f, 6f, 12.25f, 6f)
                horizontalLineToRelative(23.5f)
                curveTo(39.2f, 6f, 42f, 8.8f, 42f, 12.25f)
                verticalLineToRelative(11.43f)
                arcToRelative(2.35f, 2.35f, 0f, false, false, -1.7f, -1.41f)
                arcToRelative(9.96f, 9.96f, 0f, false, false, -0.8f, -0.16f)
                verticalLineTo(16.5f)
                horizontalLineToRelative(-31f)
                verticalLineToRelative(19.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(10.64f)
                curveToRelative(-0.5f, 0.76f, -0.79f, 1.62f, -0.87f, 2.5f)
                horizontalLineToRelative(-9.77f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineToRelative(-23.5f)
                close()
                moveToRelative(33.5f, 0f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, -3.75f)
                horizontalLineToRelative(-23.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineTo(14f)
                horizontalLineToRelative(31f)
                verticalLineToRelative(-1.75f)
                close()
                moveToRelative(0.35f, 11.96f)
                curveToRelative(0.35f, 0.09f, 0.46f, 0.53f, 0.2f, 0.79f)
                lineToRelative(-3.52f, 3.53f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 4.94f, 4.94f)
                lineTo(45f, 29.95f)
                curveToRelative(0.26f, -0.26f, 0.7f, -0.16f, 0.79f, 0.2f)
                arcToRelative(8.02f, 8.02f, 0f, false, true, -10.4f, 9.41f)
                lineToRelative(-5.42f, 5.41f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -4.94f, -4.94f)
                lineToRelative(5.4f, -5.42f)
                arcToRelative(7.99f, 7.99f, 0f, false, true, 9.42f, -10.4f)
                close()
            }
        }.build()
        return _WindowWrench48!!
    }

@Suppress("ObjectPropertyName")
private var _WindowWrench48: ImageVector? = null

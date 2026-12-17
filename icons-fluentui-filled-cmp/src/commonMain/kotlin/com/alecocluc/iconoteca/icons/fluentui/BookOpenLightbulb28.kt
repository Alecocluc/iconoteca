package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookOpenLightbulb28: ImageVector
    get() {
        if (_BookOpenLightbulb28 != null) {
            return _BookOpenLightbulb28!!
        }
        _BookOpenLightbulb28 = ImageVector.Builder(
            name = "BookOpenLightbulb28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.8f, 24.8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.48f, 1.2f)
                horizontalLineToRelative(-0.64f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.47f, -1.2f)
                lineToRelative(-0.16f, -0.8f)
                horizontalLineToRelative(3.9f)
                lineToRelative(-0.16f, 0.8f)
                close()
                moveTo(11.5f, 4f)
                curveToRelative(0.98f, 0f, 1.86f, 0.4f, 2.5f, 1.05f)
                arcTo(3.49f, 3.49f, 0f, false, true, 16.5f, 4f)
                horizontalLineTo(24f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(7.53f)
                arcToRelative(6f, 6f, 0f, false, false, -2f, -1.19f)
                verticalLineTo(6f)
                horizontalLineToRelative(-7.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(13f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(1.04f)
                curveToRelative(0.38f, 0.43f, 0.82f, 0.8f, 1.31f, 1.1f)
                lineToRelative(0.18f, 0.9f)
                horizontalLineTo(16.5f)
                curveToRelative(-0.98f, 0f, -1.86f, -0.4f, -2.5f, -1.05f)
                arcTo(3.49f, 3.49f, 0f, false, true, 11.5f, 24f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(7.5f)
                close()
                moveTo(22f, 13f)
                arcToRelative(5f, 5f, 0f, false, true, 2.26f, 9.46f)
                lineToRelative(-0.11f, 0.54f)
                horizontalLineToRelative(-4.3f)
                lineToRelative(-0.1f, -0.54f)
                arcTo(5f, 5f, 0f, false, true, 22f, 13f)
                close()
                moveTo(4f, 22f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-13f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(4f)
                verticalLineToRelative(16f)
                close()
            }
        }.build()
        return _BookOpenLightbulb28!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpenLightbulb28: ImageVector? = null

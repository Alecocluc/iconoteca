package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookOpenLightbulb20: ImageVector
    get() {
        if (_BookOpenLightbulb20 != null) {
            return _BookOpenLightbulb20!!
        }
        _BookOpenLightbulb20 = ImageVector.Builder(
            name = "BookOpenLightbulb20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(17.4f, 17f)
                lineToRelative(-0.24f, 1.2f)
                arcToRelative(1f, 1f, 0f, false, true, -0.98f, 0.8f)
                horizontalLineToRelative(-0.36f)
                arcToRelative(1f, 1f, 0f, false, true, -0.98f, -0.8f)
                lineTo(14.6f, 17f)
                horizontalLineToRelative(2.8f)
                close()
                moveTo(8f, 3f)
                curveToRelative(0.82f, 0f, 1.54f, 0.4f, 2f, 1f)
                curveToRelative(0.46f, -0.6f, 1.18f, -1f, 2f, -1f)
                horizontalLineToRelative(4.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5.04f)
                arcToRelative(3.97f, 3.97f, 0f, false, false, -1f, -0.41f)
                verticalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(12f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(1.36f)
                lineToRelative(0.02f, 0.02f)
                lineToRelative(0.04f, 0.18f)
                arcToRelative(1f, 1f, 0f, false, false, 0.24f, 0.47f)
                arcToRelative(1f, 1f, 0f, false, false, -0.06f, 0.33f)
                horizontalLineTo(12f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, -1f)
                curveToRelative(-0.46f, 0.6f, -1.18f, 1f, -2f, 1f)
                horizontalLineTo(3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 15.5f)
                verticalLineToRelative(-11f)
                curveTo(2f, 3.67f, 2.67f, 3f, 3.5f, 3f)
                horizontalLineTo(8f)
                close()
                moveTo(3.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(11f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(8f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-9f)
                curveTo(9.5f, 4.67f, 8.83f, 4f, 8f, 4f)
                horizontalLineTo(3.5f)
                close()
                moveTo(16f, 10f)
                arcToRelative(3f, 3f, 0f, false, true, 1.7f, 5.47f)
                lineToRelative(-0.1f, 0.53f)
                horizontalLineToRelative(-3.2f)
                lineToRelative(-0.1f, -0.53f)
                arcTo(3f, 3f, 0f, false, true, 16f, 10f)
                close()
            }
        }.build()
        return _BookOpenLightbulb20!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpenLightbulb20: ImageVector? = null

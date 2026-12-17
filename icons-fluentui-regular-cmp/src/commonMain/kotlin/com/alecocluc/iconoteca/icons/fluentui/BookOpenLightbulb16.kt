package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookOpenLightbulb16: ImageVector
    get() {
        if (_BookOpenLightbulb16 != null) {
            return _BookOpenLightbulb16!!
        }
        _BookOpenLightbulb16 = ImageVector.Builder(
            name = "BookOpenLightbulb16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(14.4f, 13f)
                lineToRelative(-0.24f, 1.2f)
                arcToRelative(1f, 1f, 0f, false, true, -0.98f, 0.8f)
                horizontalLineToRelative(-0.36f)
                arcToRelative(1f, 1f, 0f, false, true, -0.98f, -0.8f)
                lineTo(11.6f, 13f)
                horizontalLineToRelative(2.8f)
                close()
                moveTo(6f, 2f)
                curveToRelative(0.82f, 0f, 1.54f, 0.4f, 2f, 1f)
                curveToRelative(0.46f, -0.6f, 1.18f, -1f, 2f, -1f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(2.04f)
                arcToRelative(3.97f, 3.97f, 0f, false, false, -1f, -0.41f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(10f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(0.58f)
                lineToRelative(0.2f, 1f)
                horizontalLineTo(10f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2f, -1f)
                curveToRelative(-0.46f, 0.6f, -1.18f, 1f, -2f, 1f)
                horizontalLineTo(2.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 1f, 12.5f)
                verticalLineToRelative(-9f)
                curveTo(1f, 2.67f, 1.67f, 2f, 2.5f, 2f)
                horizontalLineTo(6f)
                close()
                moveTo(2.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(6f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-7f)
                curveTo(7.5f, 3.67f, 6.83f, 3f, 6f, 3f)
                horizontalLineTo(2.5f)
                close()
                moveTo(13f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 1.7f, 5.47f)
                lineToRelative(-0.1f, 0.53f)
                horizontalLineToRelative(-3.2f)
                lineToRelative(-0.1f, -0.53f)
                arcTo(3f, 3f, 0f, false, true, 13f, 6f)
                close()
            }
        }.build()
        return _BookOpenLightbulb16!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpenLightbulb16: ImageVector? = null

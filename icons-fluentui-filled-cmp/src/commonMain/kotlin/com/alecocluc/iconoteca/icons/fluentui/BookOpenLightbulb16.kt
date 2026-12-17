package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookOpenLightbulb16: ImageVector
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
                curveToRelative(0.79f, 0f, 1.5f, 0.33f, 2f, 0.86f)
                curveToRelative(0.5f, -0.53f, 1.21f, -0.86f, 2f, -0.86f)
                horizontalLineToRelative(3.25f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(1.79f)
                arcToRelative(3.97f, 3.97f, 0f, false, false, -1.5f, -0.5f)
                verticalLineTo(3.74f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                horizontalLineTo(10f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(0.48f)
                lineToRelative(0.3f, 1.5f)
                horizontalLineTo(10f)
                curveToRelative(-0.79f, 0f, -1.5f, -0.33f, -2f, -0.86f)
                curveToRelative(-0.5f, 0.53f, -1.21f, 0.86f, -2f, 0.86f)
                horizontalLineTo(2.75f)
                curveTo(1.78f, 14f, 1f, 13.22f, 1f, 12.25f)
                verticalLineToRelative(-8.5f)
                curveTo(1f, 2.78f, 1.78f, 2f, 2.75f, 2f)
                horizontalLineTo(6f)
                close()
                moveTo(2.75f, 3.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineTo(6f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-6.5f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(2.75f)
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

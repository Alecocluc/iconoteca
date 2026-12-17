package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookOpenLightbulb24: ImageVector
    get() {
        if (_BookOpenLightbulb24 != null) {
            return _BookOpenLightbulb24!!
        }
        _BookOpenLightbulb24 = ImageVector.Builder(
            name = "BookOpenLightbulb24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(20.9f, 21f)
                lineToRelative(-0.16f, 0.8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.47f, 1.2f)
                horizontalLineToRelative(-0.54f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.47f, -1.2f)
                lineToRelative(-0.16f, -0.8f)
                horizontalLineToRelative(3.8f)
                close()
                moveTo(10f, 4f)
                curveToRelative(0.79f, 0f, 1.5f, 0.33f, 2f, 0.86f)
                curveToRelative(0.5f, -0.53f, 1.21f, -0.86f, 2f, -0.86f)
                horizontalLineToRelative(6.25f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(12f)
                curveToRelative(-0.45f, -0.34f, -0.95f, -0.6f, -1.5f, -0.77f)
                verticalLineTo(5.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                horizontalLineTo(14f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(0.67f)
                curveToRelative(0.31f, 0.53f, 0.71f, 1f, 1.19f, 1.39f)
                lineToRelative(0.02f, 0.11f)
                horizontalLineTo(14f)
                curveToRelative(-0.79f, 0f, -1.5f, -0.33f, -2f, -0.86f)
                curveToRelative(-0.5f, 0.53f, -1.21f, 0.86f, -2f, 0.86f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 20f, 2f, 19.22f, 2f, 18.25f)
                verticalLineTo(5.75f)
                curveTo(2f, 4.78f, 2.78f, 4f, 3.75f, 4f)
                horizontalLineTo(10f)
                close()
                moveToRelative(9f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, 2.24f, 7.32f)
                lineToRelative(-0.14f, 0.68f)
                horizontalLineToRelative(-4.2f)
                lineToRelative(-0.14f, -0.68f)
                arcTo(4f, 4f, 0f, false, true, 19f, 12f)
                close()
                moveTo(3.75f, 5.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineTo(10f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(3.75f)
                close()
            }
        }.build()
        return _BookOpenLightbulb24!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpenLightbulb24: ImageVector? = null

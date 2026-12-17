package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookOpenLightbulb24: ImageVector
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
                curveToRelative(0.77f, 0f, 1.47f, 0.29f, 2f, 0.76f)
                arcTo(2.99f, 2.99f, 0f, false, true, 14f, 4f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(6f)
                arcToRelative(4.98f, 4.98f, 0f, false, false, -2f, -0.9f)
                verticalLineTo(6f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(0.42f)
                curveToRelative(0.32f, 0.74f, 0.82f, 1.39f, 1.44f, 1.89f)
                lineToRelative(0.02f, 0.11f)
                horizontalLineTo(14f)
                curveToRelative(-0.77f, 0f, -1.47f, -0.29f, -2f, -0.76f)
                curveToRelative(-0.53f, 0.47f, -1.23f, 0.76f, -2f, 0.76f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(6f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(9f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, 2.24f, 7.32f)
                lineToRelative(-0.14f, 0.68f)
                horizontalLineToRelative(-4.2f)
                lineToRelative(-0.14f, -0.68f)
                arcTo(4f, 4f, 0f, false, true, 19f, 12f)
                close()
                moveTo(4f, 18f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(4f)
                verticalLineToRelative(12f)
                close()
            }
        }.build()
        return _BookOpenLightbulb24!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpenLightbulb24: ImageVector? = null

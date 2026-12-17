package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonLightbulb24: ImageVector
    get() {
        if (_PersonLightbulb24 != null) {
            return _PersonLightbulb24!!
        }
        _PersonLightbulb24 = ImageVector.Builder(
            name = "PersonLightbulb24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.03f, 15.5f)
                curveToRelative(0.05f, -0.53f, 0.18f, -1.03f, 0.39f, -1.5f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 14f, 4f, 15f, 4f, 16.25f)
                verticalLineToRelative(0.58f)
                curveToRelative(0f, 0.89f, 0.32f, 1.75f, 0.9f, 2.43f)
                curveTo(6.47f, 21.1f, 8.85f, 22f, 12f, 22f)
                curveToRelative(1.18f, 0f, 2.24f, -0.13f, 3.2f, -0.38f)
                lineToRelative(-0.29f, -1.47f)
                curveToRelative(-0.85f, 0.23f, -1.82f, 0.35f, -2.91f, 0.35f)
                curveToRelative(-2.74f, 0f, -4.7f, -0.74f, -5.96f, -2.21f)
                curveToRelative(-0.34f, -0.4f, -0.54f, -0.93f, -0.54f, -1.46f)
                verticalLineToRelative(-0.58f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(6.78f)
                close()
                moveTo(17f, 7f)
                arcTo(5f, 5f, 0f, true, false, 7f, 7f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveTo(8.5f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -7f, 0f)
                close()
                moveTo(22f, 16f)
                arcToRelative(4f, 4f, 0f, false, true, -1.76f, 3.32f)
                lineToRelative(-0.14f, 0.68f)
                horizontalLineToRelative(-4.2f)
                lineToRelative(-0.14f, -0.68f)
                arcTo(4f, 4f, 0f, true, true, 22f, 16f)
                close()
                moveToRelative(-5.9f, 5f)
                lineToRelative(0.16f, 0.8f)
                curveToRelative(0.14f, 0.7f, 0.76f, 1.2f, 1.47f, 1.2f)
                horizontalLineToRelative(0.54f)
                curveToRelative(0.72f, 0f, 1.33f, -0.5f, 1.47f, -1.2f)
                lineToRelative(0.16f, -0.8f)
                horizontalLineToRelative(-3.8f)
                close()
            }
        }.build()
        return _PersonLightbulb24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonLightbulb24: ImageVector? = null

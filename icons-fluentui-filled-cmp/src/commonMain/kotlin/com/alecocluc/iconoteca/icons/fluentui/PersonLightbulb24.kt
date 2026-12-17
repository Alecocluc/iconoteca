package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonLightbulb24: ImageVector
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
                moveTo(13f, 16f)
                curveToRelative(0f, -0.71f, 0.15f, -1.39f, 0.42f, -2f)
                horizontalLineTo(6.25f)
                curveTo(5.01f, 14f, 4f, 15f, 4f, 16.25f)
                verticalLineToRelative(0.92f)
                curveToRelative(0f, 0.57f, 0.18f, 1.13f, 0.51f, 1.6f)
                curveTo(6.06f, 20.92f, 8.58f, 22f, 12f, 22f)
                curveToRelative(1.18f, 0f, 2.24f, -0.13f, 3.2f, -0.38f)
                lineToRelative(-0.34f, -1.73f)
                arcTo(5f, 5f, 0f, false, true, 13f, 16f)
                close()
                moveToRelative(4f, -9f)
                arcTo(5f, 5f, 0f, true, false, 7f, 7f)
                arcToRelative(5f, 5f, 0f, false, false, 10f, 0f)
                close()
                moveToRelative(5f, 9f)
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

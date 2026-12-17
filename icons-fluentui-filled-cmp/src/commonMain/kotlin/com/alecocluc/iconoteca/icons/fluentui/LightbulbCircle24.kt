package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LightbulbCircle24: ImageVector
    get() {
        if (_LightbulbCircle24 != null) {
            return _LightbulbCircle24!!
        }
        _LightbulbCircle24 = ImageVector.Builder(
            name = "LightbulbCircle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                arcToRelative(10f, 10f, 0f, true, true, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, true, 0f, -20f)
                close()
                moveToRelative(2.48f, 15f)
                horizontalLineTo(9.52f)
                lineToRelative(0.1f, 0.45f)
                lineToRelative(0.05f, 0.16f)
                lineToRelative(0.05f, 0.14f)
                curveToRelative(0.29f, 0.64f, 0.9f, 1.05f, 1.59f, 1.05f)
                horizontalLineToRelative(1.38f)
                lineToRelative(0.16f, -0.01f)
                lineToRelative(0.15f, -0.02f)
                lineToRelative(0.14f, -0.04f)
                arcToRelative(1.73f, 1.73f, 0f, false, false, 1.24f, -1.27f)
                lineToRelative(0.1f, -0.46f)
                close()
                moveTo(12f, 5.2f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, 5f)
                verticalLineToRelative(0.27f)
                lineToRelative(0.03f, 0.26f)
                lineToRelative(0.03f, 0.25f)
                arcToRelative(5f, 5f, 0f, false, false, 1.64f, 2.98f)
                lineToRelative(0.16f, 0.13f)
                lineToRelative(0.32f, 1.41f)
                horizontalLineToRelative(5.64f)
                lineToRelative(0.32f, -1.41f)
                lineToRelative(0.16f, -0.14f)
                arcToRelative(5f, 5f, 0f, false, false, 1.7f, -3.5f)
                verticalLineToRelative(-0.25f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                close()
            }
        }.build()
        return _LightbulbCircle24!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbCircle24: ImageVector? = null

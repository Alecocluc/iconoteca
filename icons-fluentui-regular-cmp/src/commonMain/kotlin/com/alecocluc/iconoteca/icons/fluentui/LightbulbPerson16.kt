package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LightbulbPerson16: ImageVector
    get() {
        if (_LightbulbPerson16 != null) {
            return _LightbulbPerson16!!
        }
        _LightbulbPerson16 = ImageVector.Builder(
            name = "LightbulbPerson16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2.45f, 6f)
                curveToRelative(0.14f, 0.14f, 0.27f, 0.31f, 0.36f, 0.51f)
                arcToRelative(4.48f, 4.48f, 0f, false, true, 4.18f, 0f)
                curveToRelative(0.09f, -0.2f, 0.22f, -0.37f, 0.36f, -0.51f)
                arcTo(3.49f, 3.49f, 0f, false, false, 8f, 3f)
                close()
                moveToRelative(-1.66f, 8f)
                horizontalLineToRelative(3.32f)
                lineToRelative(0.14f, -0.5f)
                arcToRelative(3.48f, 3.48f, 0f, false, false, -3.6f, 0f)
                lineToRelative(0.14f, 0.5f)
                close()
                moveToRelative(0.27f, 1f)
                lineToRelative(0.17f, 0.63f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, 0.37f)
                horizontalLineToRelative(1.48f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, -0.37f)
                lineToRelative(0.17f, -0.63f)
                horizontalLineTo(6.61f)
                close()
                moveTo(3.5f, 6.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 7.66f, 3.2f)
                curveToRelative(-0.1f, 0.1f, -0.16f, 0.2f, -0.19f, 0.3f)
                lineToRelative(-0.79f, 2.9f)
                arcTo(1.5f, 1.5f, 0f, false, true, 8.74f, 14f)
                horizontalLineTo(7.26f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.44f, -1.1f)
                lineToRelative(-0.8f, -2.9f)
                arcToRelative(0.65f, 0.65f, 0f, false, false, -0.18f, -0.3f)
                arcTo(4.49f, 4.49f, 0f, false, true, 3.5f, 6.5f)
                close()
                moveToRelative(3.5f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveToRelative(1f, -2f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
            }
        }.build()
        return _LightbulbPerson16!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbPerson16: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LightbulbPerson20: ImageVector
    get() {
        if (_LightbulbPerson20 != null) {
            return _LightbulbPerson20!!
        }
        _LightbulbPerson20 = ImageVector.Builder(
            name = "LightbulbPerson20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(12.83f, 16f)
                lineToRelative(-0.14f, 0.6f)
                arcToRelative(1.84f, 1.84f, 0f, false, true, -1.67f, 1.4f)
                horizontalLineTo(9.13f)
                curveToRelative(-0.82f, 0f, -1.54f, -0.52f, -1.78f, -1.26f)
                lineToRelative(-0.04f, -0.14f)
                lineToRelative(-0.14f, -0.6f)
                horizontalLineToRelative(5.66f)
                close()
                moveToRelative(0.24f, -1f)
                lineToRelative(0.2f, -0.79f)
                arcToRelative(4.98f, 4.98f, 0f, false, false, -6.53f, 0f)
                lineToRelative(0.19f, 0.79f)
                horizontalLineToRelative(6.14f)
                close()
                moveTo(10f, 12f)
                curveToRelative(-1.31f, 0f, -2.53f, 0.42f, -3.52f, 1.14f)
                lineToRelative(-0.1f, -0.45f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.17f, -0.3f)
                arcTo(6.32f, 6.32f, 0f, false, true, 4f, 8.04f)
                lineTo(4f, 7.8f)
                verticalLineToRelative(-0.2f)
                arcTo(5.91f, 5.91f, 0f, false, true, 10f, 2f)
                curveToRelative(3.31f, 0f, 6f, 2.6f, 6f, 5.8f)
                curveToRelative(0f, 1.68f, -0.75f, 3.22f, -2.2f, 4.6f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.15f, 0.2f)
                lineToRelative(-0.02f, 0.09f)
                lineToRelative(-0.11f, 0.45f)
                arcTo(5.97f, 5.97f, 0f, false, false, 10f, 12f)
                close()
                moveTo(8.5f, 8f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveTo(10f, 5.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
            }
        }.build()
        return _LightbulbPerson20!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbPerson20: ImageVector? = null

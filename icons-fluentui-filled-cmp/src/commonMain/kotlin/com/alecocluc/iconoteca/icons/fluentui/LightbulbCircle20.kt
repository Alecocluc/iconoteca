package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LightbulbCircle20: ImageVector
    get() {
        if (_LightbulbCircle20 != null) {
            return _LightbulbCircle20!!
        }
        _LightbulbCircle20 = ImageVector.Builder(
            name = "LightbulbCircle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 18f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveTo(6.5f, 8.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 5.59f, 2.81f)
                curveToRelative(-0.19f, 0.14f, -0.29f, 0.29f, -0.31f, 0.43f)
                lineToRelative(-0.05f, 0.26f)
                horizontalLineTo(8.27f)
                lineToRelative(-0.05f, -0.26f)
                curveToRelative(-0.02f, -0.14f, -0.12f, -0.3f, -0.3f, -0.43f)
                arcTo(3.5f, 3.5f, 0f, false, true, 6.5f, 8.5f)
                close()
                moveToRelative(2.18f, 5.68f)
                lineTo(8.46f, 13f)
                horizontalLineToRelative(3.08f)
                lineToRelative(-0.22f, 1.18f)
                arcToRelative(1f, 1f, 0f, false, true, -0.98f, 0.82f)
                horizontalLineToRelative(-0.68f)
                arcToRelative(1f, 1f, 0f, false, true, -0.98f, -0.82f)
                close()
            }
        }.build()
        return _LightbulbCircle20!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbCircle20: ImageVector? = null

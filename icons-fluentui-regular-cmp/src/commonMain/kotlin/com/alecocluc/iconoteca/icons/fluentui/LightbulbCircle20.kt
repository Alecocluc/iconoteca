package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LightbulbCircle20: ImageVector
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
                moveTo(10f, 3f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, -14f)
                close()
                moveToRelative(-8f, 7f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(8f, -4f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -1.69f, 4.92f)
                curveToRelative(0.2f, 0.15f, 0.35f, 0.37f, 0.4f, 0.63f)
                lineToRelative(0.08f, 0.45f)
                horizontalLineToRelative(2.42f)
                lineToRelative(0.08f, -0.45f)
                curveToRelative(0.05f, -0.26f, 0.2f, -0.48f, 0.4f, -0.63f)
                arcTo(2.74f, 2.74f, 0f, false, false, 10f, 6f)
                close()
                moveToRelative(1.02f, 7f)
                horizontalLineTo(8.98f)
                lineToRelative(0.1f, 0.6f)
                curveToRelative(0.05f, 0.23f, 0.26f, 0.4f, 0.5f, 0.4f)
                horizontalLineToRelative(0.84f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.4f)
                lineToRelative(0.1f, -0.6f)
                close()
                moveTo(6.25f, 8.75f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, 6.03f, 2.98f)
                lineToRelative(-0.39f, 2.05f)
                arcTo(1.5f, 1.5f, 0f, false, true, 10.42f, 15f)
                horizontalLineToRelative(-0.84f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.47f, -1.22f)
                lineToRelative(-0.39f, -2.04f)
                curveToRelative(0f, -0.01f, 0f, -0.02f, -0.02f, -0.03f)
                arcToRelative(3.74f, 3.74f, 0f, false, true, -1.45f, -2.96f)
                close()
            }
        }.build()
        return _LightbulbCircle20!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbCircle20: ImageVector? = null

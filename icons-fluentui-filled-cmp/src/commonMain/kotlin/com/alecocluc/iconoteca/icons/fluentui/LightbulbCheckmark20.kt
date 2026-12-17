package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LightbulbCheckmark20: ImageVector
    get() {
        if (_LightbulbCheckmark20 != null) {
            return _LightbulbCheckmark20!!
        }
        _LightbulbCheckmark20 = ImageVector.Builder(
            name = "LightbulbCheckmark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.15f, -1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(13.5f, 6.29f)
                lineToRelative(-0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveTo(14.5f, 11f)
                curveToRelative(0.17f, 0f, 0.34f, 0f, 0.5f, -0.02f)
                arcToRelative(8.2f, 8.2f, 0f, false, true, -1.2f, 1.41f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.15f, 0.22f)
                lineToRelative(-0.03f, 0.08f)
                lineToRelative(-0.3f, 1.31f)
                horizontalLineTo(6.68f)
                lineToRelative(-0.31f, -1.31f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.18f, -0.3f)
                arcTo(6.32f, 6.32f, 0f, false, true, 4f, 8.04f)
                verticalLineTo(7.6f)
                arcTo(5.91f, 5.91f, 0f, false, true, 10.25f, 2f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 4.25f, 9f)
                close()
                moveToRelative(-1.43f, 4f)
                lineToRelative(-0.38f, 1.6f)
                arcToRelative(1.84f, 1.84f, 0f, false, true, -1.67f, 1.4f)
                horizontalLineToRelative(-1.9f)
                curveToRelative(-0.81f, 0f, -1.53f, -0.52f, -1.77f, -1.26f)
                lineToRelative(-0.04f, -0.14f)
                lineToRelative(-0.38f, -1.6f)
                horizontalLineToRelative(6.14f)
                close()
            }
        }.build()
        return _LightbulbCheckmark20!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbCheckmark20: ImageVector? = null

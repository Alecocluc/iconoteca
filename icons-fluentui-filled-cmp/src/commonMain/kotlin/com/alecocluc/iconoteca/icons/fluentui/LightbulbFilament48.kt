package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LightbulbFilament48: ImageVector
    get() {
        if (_LightbulbFilament48 != null) {
            return _LightbulbFilament48!!
        }
        _LightbulbFilament48 = ImageVector.Builder(
            name = "LightbulbFilament48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4f)
                arcToRelative(14.5f, 14.5f, 0f, false, false, -9.78f, 25.2f)
                curveToRelative(0.45f, 0.42f, 0.75f, 0.88f, 0.87f, 1.36f)
                lineToRelative(1.27f, 4.94f)
                horizontalLineToRelative(6.39f)
                verticalLineToRelative(-14f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(6.4f)
                lineToRelative(1.26f, -4.95f)
                curveToRelative(0.12f, -0.47f, 0.42f, -0.94f, 0.87f, -1.35f)
                arcTo(14.5f, 14.5f, 0f, false, false, 24f, 4f)
                close()
                moveToRelative(7f, 34f)
                horizontalLineTo(17f)
                lineToRelative(0.62f, 2.43f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 4.6f, 3.57f)
                horizontalLineToRelative(3.56f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 4.6f, -3.57f)
                lineToRelative(0.63f, -2.43f)
                close()
                moveToRelative(-5.75f, -25.75f)
                verticalLineToRelative(3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                close()
                moveToRelative(7.38f, 3.12f)
                curveToRelative(0.49f, 0.48f, 0.49f, 1.28f, 0f, 1.76f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.76f, -1.77f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.76f, 0f)
                close()
                moveToRelative(-13f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -1.77f, 1.76f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 1.77f, -1.76f)
                lineToRelative(2.5f, 2.5f)
                close()
            }
        }.build()
        return _LightbulbFilament48!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbFilament48: ImageVector? = null

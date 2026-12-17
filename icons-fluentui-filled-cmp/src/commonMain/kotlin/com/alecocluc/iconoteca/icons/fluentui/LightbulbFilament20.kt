package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LightbulbFilament20: ImageVector
    get() {
        if (_LightbulbFilament20 != null) {
            return _LightbulbFilament20!!
        }
        _LightbulbFilament20 = ImageVector.Builder(
            name = "LightbulbFilament20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(13.07f, 15f)
                lineToRelative(-0.38f, 1.6f)
                arcToRelative(1.84f, 1.84f, 0f, false, true, -1.67f, 1.4f)
                horizontalLineTo(9.13f)
                curveToRelative(-0.82f, 0f, -1.54f, -0.52f, -1.78f, -1.26f)
                lineToRelative(-0.04f, -0.14f)
                lineToRelative(-0.38f, -1.6f)
                horizontalLineToRelative(6.14f)
                close()
                moveTo(10f, 2f)
                curveToRelative(3.31f, 0f, 6f, 2.6f, 6f, 5.8f)
                curveToRelative(0f, 1.68f, -0.75f, 3.22f, -2.2f, 4.6f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.15f, 0.2f)
                lineToRelative(-0.02f, 0.09f)
                lineTo(13.3f, 14f)
                horizontalLineTo(10.5f)
                verticalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                verticalLineTo(14f)
                horizontalLineTo(6.69f)
                lineToRelative(-0.31f, -1.31f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.17f, -0.3f)
                arcTo(6.32f, 6.32f, 0f, false, true, 4f, 8.04f)
                lineTo(4f, 7.8f)
                verticalLineToRelative(-0.2f)
                arcTo(5.91f, 5.91f, 0f, false, true, 10f, 2f)
                close()
                moveToRelative(-0.5f, 4.5f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                close()
                moveToRelative(3.35f, 0.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-0.71f, 0.71f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(0.71f, -0.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveToRelative(-5f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.71f)
                lineToRelative(0.7f, 0.7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.71f, -0.7f)
                lineToRelative(-0.7f, -0.7f)
                close()
            }
        }.build()
        return _LightbulbFilament20!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbFilament20: ImageVector? = null

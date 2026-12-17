package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LightbulbFilament16: ImageVector
    get() {
        if (_LightbulbFilament16 != null) {
            return _LightbulbFilament16!!
        }
        _LightbulbFilament16 = ImageVector.Builder(
            name = "LightbulbFilament16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.83f, 3.31f)
                arcToRelative(4.55f, 4.55f, 0f, false, true, 6.35f, -0.03f)
                curveToRelative(0.81f, 0.8f, 1.32f, 1.9f, 1.32f, 3.1f)
                curveToRelative(0f, 1.3f, -0.58f, 2.45f, -1.62f, 3.44f)
                lineToRelative(-0.3f, 1.18f)
                horizontalLineTo(8.5f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                verticalLineTo(11f)
                horizontalLineTo(5.47f)
                lineToRelative(-0.23f, -0.96f)
                curveTo(4.15f, 8.9f, 3.56f, 7.82f, 3.5f, 6.58f)
                verticalLineToRelative(-0.04f)
                curveToRelative(0.04f, -1.3f, 0.53f, -2.42f, 1.33f, -3.23f)
                close()
                moveTo(7.5f, 4.5f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                close()
                moveToRelative(3.08f, 0.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-0.72f, 0.7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.71f, 0.7f)
                lineToRelative(0.7f, -0.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveToRelative(-4.48f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(0.7f, 0.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-0.7f, -0.7f)
                close()
                moveTo(5.7f, 12f)
                lineToRelative(0.24f, 0.98f)
                verticalLineTo(13f)
                arcToRelative(1.52f, 1.52f, 0f, false, false, 1.42f, 1f)
                horizontalLineToRelative(1.41f)
                curveToRelative(0.31f, -0.03f, 0.6f, -0.16f, 0.84f, -0.35f)
                curveToRelative(0.23f, -0.2f, 0.4f, -0.46f, 0.48f, -0.78f)
                lineToRelative(0.23f, -0.87f)
                horizontalLineTo(5.7f)
                close()
            }
        }.build()
        return _LightbulbFilament16!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbFilament16: ImageVector? = null

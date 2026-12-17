package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LightbulbFilament16: ImageVector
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
                moveTo(7.5f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-1f)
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
                moveTo(8f, 2f)
                curveToRelative(-1.23f, 0f, -2.35f, 0.48f, -3.17f, 1.31f)
                curveToRelative(-0.8f, 0.81f, -1.29f, 1.94f, -1.33f, 3.23f)
                verticalLineToRelative(0.04f)
                curveToRelative(0.06f, 1.24f, 0.65f, 2.33f, 1.74f, 3.46f)
                lineToRelative(0.7f, 2.94f)
                verticalLineTo(13f)
                arcToRelative(1.52f, 1.52f, 0f, false, false, 1.42f, 1f)
                horizontalLineToRelative(1.41f)
                curveToRelative(0.31f, -0.03f, 0.6f, -0.16f, 0.84f, -0.35f)
                curveToRelative(0.23f, -0.2f, 0.4f, -0.46f, 0.48f, -0.78f)
                lineToRelative(0.8f, -3.05f)
                arcTo(4.72f, 4.72f, 0f, false, false, 12.5f, 6.4f)
                curveToRelative(0f, -1.22f, -0.5f, -2.31f, -1.32f, -3.1f)
                arcTo(4.55f, 4.55f, 0f, false, false, 8f, 2f)
                close()
                moveTo(5.54f, 4.01f)
                arcTo(3.55f, 3.55f, 0f, false, true, 10.48f, 4f)
                arcTo(3.32f, 3.32f, 0f, false, true, 11.5f, 6.4f)
                curveToRelative(0f, 0.99f, -0.45f, 1.92f, -1.4f, 2.8f)
                lineToRelative(-0.11f, 0.1f)
                lineTo(9.54f, 11f)
                horizontalLineTo(8.5f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(11f)
                horizontalLineToRelative(-1f)
                lineToRelative(-0.35f, -1.46f)
                lineToRelative(-0.1f, -0.1f)
                curveTo(5f, 8.37f, 4.55f, 7.48f, 4.5f, 6.56f)
                arcTo(3.76f, 3.76f, 0f, false, true, 5.54f, 4f)
                close()
                moveTo(6.74f, 12f)
                horizontalLineToRelative(2.54f)
                lineToRelative(-0.16f, 0.63f)
                verticalLineToRelative(0.01f)
                arcToRelative(0.45f, 0.45f, 0f, false, true, -0.16f, 0.24f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.26f, 0.12f)
                horizontalLineTo(7.36f)
                arcToRelative(0.52f, 0.52f, 0f, false, true, -0.3f, -0.1f)
                arcToRelative(0.46f, 0.46f, 0f, false, true, -0.16f, -0.2f)
                lineToRelative(-0.17f, -0.7f)
                close()
            }
        }.build()
        return _LightbulbFilament16!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbFilament16: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LightbulbFilament24: ImageVector
    get() {
        if (_LightbulbFilament24 != null) {
            return _LightbulbFilament24!!
        }
        _LightbulbFilament24 = ImageVector.Builder(
            name = "LightbulbFilament24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.54f, 19f)
                lineToRelative(-0.3f, 1.26f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -2.01f, 1.73f)
                lineToRelative(-0.17f, 0.01f)
                horizontalLineToRelative(-2.12f)
                curveToRelative(-0.99f, 0f, -1.85f, -0.65f, -2.14f, -1.58f)
                lineToRelative(-0.05f, -0.16f)
                lineTo(8.46f, 19f)
                horizontalLineToRelative(7.08f)
                close()
                moveTo(12f, 2f)
                curveToRelative(4f, 0f, 7.25f, 3.25f, 7.25f, 7.25f)
                curveToRelative(0f, 2.14f, -0.94f, 4.1f, -2.77f, 5.84f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.07f, 0.13f)
                lineToRelative(-0.52f, 2.28f)
                horizontalLineToRelative(-3.14f)
                verticalLineToRelative(-6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(6.75f)
                horizontalLineTo(8.11f)
                lineToRelative(-0.52f, -2.28f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.07f, -0.13f)
                curveToRelative(-1.83f, -1.75f, -2.77f, -3.7f, -2.77f, -5.84f)
                curveTo(4.75f, 5.25f, 8f, 2f, 12f, 2f)
                close()
                moveToRelative(-0.75f, 4.75f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                close()
                moveToRelative(5.03f, 1.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-1.06f, 1.06f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(1.06f, -1.06f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                close()
                moveToRelative(-7.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineToRelative(1.06f, 1.06f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineTo(8.78f, 8.22f)
                close()
            }
        }.build()
        return _LightbulbFilament24!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbFilament24: ImageVector? = null

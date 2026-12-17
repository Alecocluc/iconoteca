package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LightbulbPerson28: ImageVector
    get() {
        if (_LightbulbPerson28 != null) {
            return _LightbulbPerson28!!
        }
        _LightbulbPerson28 = ImageVector.Builder(
            name = "LightbulbPerson28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 11f)
                arcToRelative(9f, 9f, 0f, true, true, 14.8f, 6.89f)
                curveToRelative(-0.16f, 0.13f, -0.3f, 0.26f, -0.4f, 0.4f)
                arcToRelative(8.96f, 8.96f, 0f, false, false, -10.8f, 0f)
                arcToRelative(2.86f, 2.86f, 0f, false, false, -0.4f, -0.4f)
                arcTo(8.98f, 8.98f, 0f, false, true, 5f, 11f)
                close()
                moveToRelative(9f, 7f)
                curveToRelative(1.84f, 0f, 3.53f, 0.66f, 4.84f, 1.77f)
                lineToRelative(-0.3f, 1.23f)
                horizontalLineTo(9.46f)
                lineToRelative(-0.3f, -1.23f)
                curveToRelative(1.3f, -1.1f, 3f, -1.77f, 4.84f, -1.77f)
                close()
                moveToRelative(-4.18f, 4.5f)
                lineToRelative(0.24f, 1f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 3.16f, 2.5f)
                horizontalLineToRelative(1.56f)
                curveToRelative(1.5f, 0f, 2.8f, -1.03f, 3.16f, -2.5f)
                lineToRelative(0.24f, -1f)
                horizontalLineTo(9.82f)
                close()
                moveTo(11.5f, 11f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveTo(14f, 7f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
        }.build()
        return _LightbulbPerson28!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbPerson28: ImageVector? = null

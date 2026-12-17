package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LightbulbPerson16: ImageVector
    get() {
        if (_LightbulbPerson16 != null) {
            return _LightbulbPerson16!!
        }
        _LightbulbPerson16 = ImageVector.Builder(
            name = "LightbulbPerson16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -3.16f, 7.7f)
                curveToRelative(0.1f, 0.1f, 0.16f, 0.2f, 0.19f, 0.3f)
                lineToRelative(0.13f, 0.5f)
                arcToRelative(4.48f, 4.48f, 0f, false, true, 5.68f, 0f)
                lineToRelative(0.13f, -0.5f)
                curveToRelative(0.03f, -0.1f, 0.09f, -0.2f, 0.19f, -0.3f)
                arcTo(4.49f, 4.49f, 0f, false, false, 8f, 2f)
                close()
                moveTo(5.57f, 12f)
                lineToRelative(-0.1f, -0.4f)
                arcToRelative(3.49f, 3.49f, 0f, false, true, 5.07f, 0f)
                lineToRelative(-0.11f, 0.4f)
                horizontalLineTo(5.57f)
                close()
                moveToRelative(0.28f, 1f)
                curveToRelative(0.21f, 0.6f, 0.77f, 1f, 1.41f, 1f)
                horizontalLineToRelative(1.48f)
                curveToRelative(0.64f, 0f, 1.2f, -0.4f, 1.41f, -1f)
                horizontalLineToRelative(-4.3f)
                close()
                moveTo(7f, 6.5f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveToRelative(1f, -2f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -4f)
                close()
            }
        }.build()
        return _LightbulbPerson16!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbPerson16: ImageVector? = null

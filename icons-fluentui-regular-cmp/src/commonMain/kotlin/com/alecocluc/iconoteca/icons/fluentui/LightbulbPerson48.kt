package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LightbulbPerson48: ImageVector
    get() {
        if (_LightbulbPerson48 != null) {
            return _LightbulbPerson48!!
        }
        _LightbulbPerson48 = ImageVector.Builder(
            name = "LightbulbPerson48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 18.5f)
                arcToRelative(12f, 12f, 0f, true, true, 20.1f, 8.85f)
                curveToRelative(-0.43f, 0.4f, -0.83f, 0.88f, -1.14f, 1.43f)
                arcToRelative(14.43f, 14.43f, 0f, false, false, -13.92f, 0f)
                curveToRelative(-0.3f, -0.55f, -0.7f, -1.03f, -1.14f, -1.43f)
                curveTo(13.5f, 25.15f, 12f, 22f, 12f, 18.5f)
                close()
                moveToRelative(5.83f, 12.7f)
                arcToRelative(11.94f, 11.94f, 0f, false, true, 12.34f, 0f)
                lineToRelative(-0.85f, 3.3f)
                horizontalLineTo(18.68f)
                lineToRelative(-0.85f, -3.3f)
                close()
                moveToRelative(2.2f, 8.6f)
                lineToRelative(-0.71f, -2.8f)
                horizontalLineToRelative(9.36f)
                lineToRelative(-0.72f, 2.8f)
                curveToRelative(-0.25f, 1f, -1.15f, 1.7f, -2.18f, 1.7f)
                horizontalLineToRelative(-3.56f)
                curveToRelative(-1.03f, 0f, -1.93f, -0.7f, -2.18f, -1.7f)
                close()
                moveTo(24f, 4f)
                arcToRelative(14.5f, 14.5f, 0f, false, false, -9.79f, 25.2f)
                curveToRelative(0.45f, 0.4f, 0.75f, 0.87f, 0.87f, 1.34f)
                lineToRelative(2.53f, 9.89f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 4.6f, 3.57f)
                horizontalLineToRelative(3.57f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 4.6f, -3.57f)
                lineToRelative(2.54f, -9.89f)
                curveToRelative(0.12f, -0.47f, 0.42f, -0.93f, 0.87f, -1.34f)
                arcTo(14.5f, 14.5f, 0f, false, false, 24f, 4f)
                close()
                moveToRelative(-4.5f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
                moveToRelative(4.5f, -7f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, -14f)
                close()
            }
        }.build()
        return _LightbulbPerson48!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbPerson48: ImageVector? = null

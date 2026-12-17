package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LightbulbPerson48: ImageVector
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
                moveTo(24f, 4f)
                arcToRelative(14.5f, 14.5f, 0f, false, false, -9.79f, 25.2f)
                curveToRelative(0.45f, 0.4f, 0.75f, 0.87f, 0.87f, 1.34f)
                verticalLineToRelative(0.02f)
                arcTo(14.44f, 14.44f, 0f, false, true, 24f, 27.5f)
                curveToRelative(3.36f, 0f, 6.46f, 1.14f, 8.92f, 3.06f)
                verticalLineToRelative(-0.02f)
                curveToRelative(0.12f, -0.47f, 0.42f, -0.93f, 0.87f, -1.34f)
                arcTo(14.5f, 14.5f, 0f, false, false, 24f, 4f)
                close()
                moveToRelative(8.22f, 29.26f)
                arcToRelative(11.96f, 11.96f, 0f, false, false, -16.44f, 0f)
                lineToRelative(0.57f, 2.24f)
                horizontalLineToRelative(15.3f)
                lineToRelative(0.57f, -2.24f)
                close()
                moveTo(17f, 38f)
                lineToRelative(0.62f, 2.43f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 4.6f, 3.57f)
                horizontalLineToRelative(3.57f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 4.6f, -3.57f)
                lineToRelative(0.63f, -2.43f)
                horizontalLineTo(16.99f)
                close()
                moveTo(24f, 14f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -9f)
                close()
                moveToRelative(-7f, 4.5f)
                arcToRelative(7f, 7f, 0f, true, true, 14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, -14f, 0f)
                close()
            }
        }.build()
        return _LightbulbPerson48!!
    }

@Suppress("ObjectPropertyName")
private var _LightbulbPerson48: ImageVector? = null

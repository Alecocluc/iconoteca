package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Broom28: ImageVector
    get() {
        if (_Broom28 != null) {
            return _Broom28!!
        }
        _Broom28 = ImageVector.Builder(
            name = "Broom28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.78f, 3.28f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-8.26f, 8.26f)
                arcToRelative(6.75f, 6.75f, 0f, false, false, -8.98f, 0.5f)
                lineToRelative(-0.7f, 0.67f)
                lineToRelative(-4.42f, 2.71f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.14f, 1.17f)
                lineToRelative(10.25f, 10.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.17f, -0.14f)
                lineToRelative(2.7f, -4.43f)
                lineToRelative(0.69f, -0.69f)
                arcToRelative(6.75f, 6.75f, 0f, false, false, 0.5f, -8.98f)
                lineToRelative(8.25f, -8.26f)
                close()
                moveTo(3.95f, 15.14f)
                lineToRelative(3.19f, -1.94f)
                lineToRelative(7.66f, 7.66f)
                lineToRelative(-1.94f, 3.19f)
                lineToRelative(-8.9f, -8.9f)
                close()
                moveToRelative(12.01f, 4.32f)
                lineToRelative(-0.22f, 0.22f)
                lineToRelative(-7.42f, -7.42f)
                lineToRelative(0.21f, -0.22f)
                arcToRelative(5.25f, 5.25f, 0f, true, true, 7.43f, 7.42f)
                close()
            }
        }.build()
        return _Broom28!!
    }

@Suppress("ObjectPropertyName")
private var _Broom28: ImageVector? = null

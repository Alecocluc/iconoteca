package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleSettings32: ImageVector
    get() {
        if (_PeopleSettings32 != null) {
            return _PeopleSettings32!!
        }
        _PeopleSettings32 = ImageVector.Builder(
            name = "PeopleSettings32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(25.3f, 16.86f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 2.75f, 1.6f)
                lineToRelative(-0.5f, 1.72f)
                curveToRelative(-0.23f, 0.83f, 0.27f, 1.68f, 1.1f, 1.9f)
                lineToRelative(1.7f, 0.42f)
                arcToRelative(7.54f, 7.54f, 0f, false, true, -0.04f, 3.18f)
                lineToRelative(-1.54f, 0.36f)
                arcToRelative(1.52f, 1.52f, 0f, false, false, -1.11f, 1.92f)
                lineToRelative(0.46f, 1.52f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -2.73f, 1.63f)
                lineToRelative(-1.24f, -1.27f)
                curveToRelative(-0.6f, -0.62f, -1.6f, -0.62f, -2.2f, 0f)
                lineToRelative(-1.25f, 1.3f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, -2.75f, -1.6f)
                lineToRelative(0.5f, -1.72f)
                arcToRelative(1.52f, 1.52f, 0f, false, false, -1.1f, -1.9f)
                lineToRelative(-1.7f, -0.42f)
                arcToRelative(7.53f, 7.53f, 0f, false, true, 0.04f, -3.19f)
                lineToRelative(1.54f, -0.35f)
                arcToRelative(1.52f, 1.52f, 0f, false, false, 1.11f, -1.92f)
                lineToRelative(-0.46f, -1.52f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 2.73f, -1.63f)
                lineToRelative(1.24f, 1.27f)
                curveToRelative(0.6f, 0.62f, 1.6f, 0.62f, 2.2f, 0f)
                lineToRelative(1.25f, -1.3f)
                close()
                moveTo(16f, 17f)
                curveToRelative(0.39f, 0f, 0.76f, 0.08f, 1.1f, 0.2f)
                arcToRelative(8.98f, 8.98f, 0f, false, false, -2.97f, 8.35f)
                curveToRelative(-0.99f, 0.28f, -2.19f, 0.45f, -3.63f, 0.45f)
                curveTo(2.04f, 26f, 2f, 20.2f, 2f, 20.15f)
                verticalLineTo(20f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(11f)
                close()
                moveToRelative(7f, 5f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveTo(10.5f, 4f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, 0f, 11f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 0f, -11f)
                close()
                moveTo(23f, 7f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                close()
            }
        }.build()
        return _PeopleSettings32!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleSettings32: ImageVector? = null

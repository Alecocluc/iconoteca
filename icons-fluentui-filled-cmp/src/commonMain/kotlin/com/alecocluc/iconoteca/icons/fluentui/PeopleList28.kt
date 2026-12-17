package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleList28: ImageVector
    get() {
        if (_PeopleList28 != null) {
            return _PeopleList28!!
        }
        _PeopleList28 = ImageVector.Builder(
            name = "PeopleList28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 14f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(14f, -3.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
                moveTo(2f, 18.25f)
                curveTo(2f, 17.01f, 3f, 16f, 4.25f, 16f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.24f, 0f, 0.46f, 0.04f, 0.68f, 0.1f)
                arcToRelative(1.74f, 1.74f, 0f, false, false, 0.42f, 2.65f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -0.05f, 2.97f)
                arcToRelative(5.2f, 5.2f, 0f, false, true, -0.39f, 0.4f)
                curveTo(14.34f, 23.14f, 12.53f, 24f, 9.5f, 24f)
                curveTo(2f, 24f, 2f, 18.75f, 2f, 18.75f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(14.75f, -1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-8.5f)
                close()
                moveToRelative(0f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-8.5f)
                close()
                moveToRelative(0f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-8.5f)
                close()
            }
        }.build()
        return _PeopleList28!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleList28: ImageVector? = null

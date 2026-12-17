package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleList24: ImageVector
    get() {
        if (_PeopleList24 != null) {
            return _PeopleList24!!
        }
        _PeopleList24 = ImageVector.Builder(
            name = "PeopleList24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 12f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveToRelative(9f, 0f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 6f)
                close()
                moveTo(4.25f, 14f)
                curveTo(3.01f, 14f, 2f, 15f, 2f, 16.25f)
                verticalLineToRelative(0.25f)
                reflectiveCurveTo(2f, 21f, 8f, 21f)
                curveToRelative(1.85f, 0f, 3.14f, -0.43f, 4.02f, -1.02f)
                curveToRelative(0.06f, -0.38f, 0.24f, -0.72f, 0.5f, -0.98f)
                arcToRelative(1.74f, 1.74f, 0f, false, true, 0f, -2.5f)
                arcToRelative(1.74f, 1.74f, 0f, false, true, -0.1f, -2.4f)
                curveToRelative(-0.2f, -0.06f, -0.43f, -0.1f, -0.67f, -0.1f)
                horizontalLineToRelative(-7.5f)
                close()
                moveToRelative(9.5f, 0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-7.5f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-7.5f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-7.5f)
                close()
            }
        }.build()
        return _PeopleList24!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleList24: ImageVector? = null

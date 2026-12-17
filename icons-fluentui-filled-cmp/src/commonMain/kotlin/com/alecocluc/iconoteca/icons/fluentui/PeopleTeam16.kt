package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleTeam16: ImageVector
    get() {
        if (_PeopleTeam16 != null) {
            return _PeopleTeam16!!
        }
        _PeopleTeam16 = ImageVector.Builder(
            name = "PeopleTeam16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(4.5f, 1f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(-9f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(5f, 8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(3f)
                arcToRelative(3.02f, 3.02f, 0f, false, true, -0.15f, 0.93f)
                arcTo(3f, 3f, 0f, false, true, 5f, 11f)
                verticalLineTo(8f)
                close()
                moveTo(4f, 8f)
                curveToRelative(0f, -0.36f, 0.1f, -0.7f, 0.27f, -1f)
                horizontalLineTo(2f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 3.44f, 2.32f)
                arcTo(3.98f, 3.98f, 0f, false, true, 4f, 11f)
                verticalLineTo(8f)
                close()
                moveToRelative(8f, 0f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.65f, -0.16f, 1.27f, -0.44f, 1.82f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15f, 10.5f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-2.27f)
                arcTo(2f, 2f, 0f, false, true, 12f, 8f)
                close()
            }
        }.build()
        return _PeopleTeam16!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleTeam16: ImageVector? = null

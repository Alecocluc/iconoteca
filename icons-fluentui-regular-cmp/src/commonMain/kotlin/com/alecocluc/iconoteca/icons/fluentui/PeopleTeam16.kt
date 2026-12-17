package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleTeam16: ImageVector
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
                moveTo(6f, 4f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(2f, -1f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(3f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveToRelative(1.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                close()
                moveToRelative(-9f, -1f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(3f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
                moveTo(4.27f, 7f)
                arcTo(2f, 2f, 0f, false, false, 4f, 8f)
                horizontalLineTo(2f)
                verticalLineToRelative(2.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.1f, 1.38f)
                curveToRelative(0.07f, 0.33f, 0.19f, 0.64f, 0.34f, 0.94f)
                arcTo(2.5f, 2.5f, 0f, false, true, 1f, 10.5f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(2.27f)
                close()
                moveToRelative(7.3f, 5.82f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15f, 10.5f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-2.27f)
                arcTo(2f, 2f, 0f, false, true, 12f, 8f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.1f, 1.38f)
                curveToRelative(-0.07f, 0.33f, -0.19f, 0.64f, -0.34f, 0.94f)
                close()
                moveTo(6f, 7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3f)
                arcToRelative(3f, 3f, 0f, false, false, 6f, 0f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6f)
                close()
                moveToRelative(0f, 1f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _PeopleTeam16!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleTeam16: ImageVector? = null

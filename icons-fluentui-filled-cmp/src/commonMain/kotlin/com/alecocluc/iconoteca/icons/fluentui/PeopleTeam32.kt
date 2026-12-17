package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleTeam32: ImageVector
    get() {
        if (_PeopleTeam32 != null) {
            return _PeopleTeam32!!
        }
        _PeopleTeam32 = ImageVector.Builder(
            name = "PeopleTeam32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 11f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveToRelative(-6f, -3.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
                moveToRelative(19f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
                moveTo(9.38f, 13f)
                arcToRelative(3.98f, 3.98f, 0f, false, false, -0.88f, 2.5f)
                verticalLineTo(23f)
                curveToRelative(0f, 1.23f, 0.3f, 2.4f, 0.83f, 3.43f)
                arcTo(5f, 5f, 0f, false, true, 2f, 22f)
                verticalLineToRelative(-6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 13f)
                horizontalLineToRelative(4.88f)
                close()
                moveToRelative(13.3f, 13.43f)
                curveToRelative(0.52f, -1.03f, 0.82f, -2.2f, 0.82f, -3.43f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -0.95f, -0.33f, -1.82f, -0.88f, -2.5f)
                horizontalLineToRelative(4.88f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineTo(22f)
                arcToRelative(5f, 5f, 0f, false, true, -7.33f, 4.43f)
                close()
                moveTo(12.5f, 13f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, 2.5f)
                verticalLineTo(23f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineToRelative(-7.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _PeopleTeam32!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleTeam32: ImageVector? = null

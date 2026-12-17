package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleTeam20: ImageVector
    get() {
        if (_PeopleTeam20 != null) {
            return _PeopleTeam20!!
        }
        _PeopleTeam20 = ImageVector.Builder(
            name = "PeopleTeam20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 4.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(5f, 0.5f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
                moveToRelative(-13f, 2f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveTo(6f, 9.25f)
                curveTo(6f, 8.56f, 6.56f, 8f, 7.25f, 8f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineTo(14f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(9.25f)
                close()
                moveToRelative(-1f, 0f)
                curveToRelative(0f, -0.46f, 0.14f, -0.9f, 0.38f, -1.25f)
                horizontalLineTo(3.25f)
                curveTo(2.56f, 8f, 2f, 8.56f, 2f, 9.25f)
                verticalLineTo(13f)
                arcToRelative(3f, 3f, 0f, false, false, 3.4f, 2.97f)
                curveTo(5.14f, 15.37f, 5f, 14.7f, 5f, 14f)
                verticalLineTo(9.25f)
                close()
                moveTo(15f, 14f)
                curveToRelative(0f, 0.7f, -0.14f, 1.37f, -0.4f, 1.97f)
                arcTo(3f, 3f, 0f, false, false, 18f, 13f)
                verticalLineTo(9.25f)
                curveTo(18f, 8.56f, 17.44f, 8f, 16.75f, 8f)
                horizontalLineToRelative(-2.13f)
                curveToRelative(0.24f, 0.36f, 0.38f, 0.79f, 0.38f, 1.25f)
                verticalLineTo(14f)
                close()
            }
        }.build()
        return _PeopleTeam20!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleTeam20: ImageVector? = null

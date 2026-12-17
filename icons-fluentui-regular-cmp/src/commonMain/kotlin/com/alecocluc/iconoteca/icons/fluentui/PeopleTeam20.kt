package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleTeam20: ImageVector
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
                moveTo(10f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(7.5f, 4.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveToRelative(8f, -0.5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -2f)
                close()
                moveToRelative(-2f, 1f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(-10f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveToRelative(1f, -2f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, -4f)
                close()
                moveToRelative(0.6f, 12f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(9.25f)
                curveToRelative(0f, -0.14f, 0.11f, -0.25f, 0.25f, -0.25f)
                horizontalLineToRelative(1.76f)
                curveToRelative(0.04f, -0.37f, 0.17f, -0.7f, 0.37f, -1f)
                horizontalLineTo(3.25f)
                curveTo(2.56f, 8f, 2f, 8.56f, 2f, 9.25f)
                verticalLineTo(13f)
                arcToRelative(3f, 3f, 0f, false, false, 3.4f, 2.97f)
                arcToRelative(4.96f, 4.96f, 0f, false, true, -0.3f, -0.97f)
                close()
                moveToRelative(9.5f, 0.97f)
                arcTo(3f, 3f, 0f, false, false, 18f, 13f)
                verticalLineTo(9.25f)
                curveTo(18f, 8.56f, 17.44f, 8f, 16.75f, 8f)
                horizontalLineToRelative(-2.13f)
                curveToRelative(0.2f, 0.3f, 0.33f, 0.63f, 0.37f, 1f)
                horizontalLineToRelative(1.76f)
                curveToRelative(0.14f, 0f, 0.25f, 0.11f, 0.25f, 0.25f)
                verticalLineTo(13f)
                arcToRelative(2f, 2f, 0f, false, true, -2.1f, 2f)
                curveToRelative(-0.07f, 0.34f, -0.17f, 0.66f, -0.3f, 0.97f)
                close()
                moveTo(7.25f, 8f)
                curveTo(6.56f, 8f, 6f, 8.56f, 6f, 9.25f)
                verticalLineTo(14f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(9.25f)
                curveTo(14f, 8.56f, 13.44f, 8f, 12.75f, 8f)
                horizontalLineToRelative(-5.5f)
                close()
                moveTo(7f, 9.25f)
                curveToRelative(0f, -0.14f, 0.11f, -0.25f, 0.25f, -0.25f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.14f, 0f, 0.25f, 0.11f, 0.25f, 0.25f)
                verticalLineTo(14f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                verticalLineTo(9.25f)
                close()
            }
        }.build()
        return _PeopleTeam20!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleTeam20: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleTeam48: ImageVector
    get() {
        if (_PeopleTeam48 != null) {
            return _PeopleTeam48!!
        }
        _PeopleTeam48 = ImageVector.Builder(
            name = "PeopleTeam48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 11f)
                arcToRelative(6f, 6f, 0f, true, true, 12f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
                moveToRelative(19f, -4f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, -10f)
                close()
                moveTo(11f, 7f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, -10f)
                close()
                moveToRelative(8.25f, 12f)
                arcTo(4.25f, 4.25f, 0f, false, false, 15f, 23.25f)
                verticalLineTo(34f)
                arcToRelative(9f, 9f, 0f, true, false, 18f, 0f)
                verticalLineTo(23.25f)
                curveTo(33f, 20.9f, 31.1f, 19f, 28.75f, 19f)
                horizontalLineToRelative(-9.5f)
                close()
                moveTo(13f, 23.25f)
                curveToRelative(0f, -1.6f, 0.6f, -3.06f, 1.6f, -4.17f)
                arcToRelative(4.27f, 4.27f, 0f, false, false, -0.85f, -0.08f)
                horizontalLineToRelative(-5.5f)
                arcTo(4.25f, 4.25f, 0f, false, false, 4f, 23.25f)
                verticalLineTo(33f)
                arcToRelative(7f, 7f, 0f, false, false, 10.3f, 6.18f)
                curveToRelative(-0.83f, -1.54f, -1.3f, -3.3f, -1.3f, -5.18f)
                verticalLineTo(23.25f)
                close()
                moveTo(35f, 34f)
                curveToRelative(0f, 1.87f, -0.47f, 3.64f, -1.3f, 5.18f)
                arcTo(7f, 7f, 0f, false, false, 44f, 33f)
                verticalLineToRelative(-9.75f)
                curveTo(44f, 20.9f, 42.1f, 19f, 39.75f, 19f)
                horizontalLineToRelative(-5.5f)
                curveToRelative(-0.29f, 0f, -0.57f, 0.03f, -0.84f, 0.08f)
                arcTo(6.23f, 6.23f, 0f, false, true, 35f, 23.25f)
                verticalLineTo(34f)
                close()
            }
        }.build()
        return _PeopleTeam48!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleTeam48: ImageVector? = null

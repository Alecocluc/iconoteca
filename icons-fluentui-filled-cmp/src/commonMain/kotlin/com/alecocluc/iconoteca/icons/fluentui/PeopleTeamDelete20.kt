package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleTeamDelete20: ImageVector
    get() {
        if (_PeopleTeamDelete20 != null) {
            return _PeopleTeamDelete20!!
        }
        _PeopleTeamDelete20 = ImageVector.Builder(
            name = "PeopleTeamDelete20",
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
                curveToRelative(0.61f, 0f, 1.12f, 0.44f, 1.23f, 1.02f)
                arcTo(5.5f, 5.5f, 0f, false, false, 10.25f, 18f)
                lineTo(10f, 18f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(9.25f)
                close()
                moveToRelative(8.99f, -0.23f)
                curveToRelative(1.14f, 0.1f, 2.18f, 0.55f, 3.01f, 1.24f)
                verticalLineTo(9.25f)
                curveTo(18f, 8.56f, 17.44f, 8f, 16.75f, 8f)
                horizontalLineToRelative(-2.13f)
                curveToRelative(0.2f, 0.3f, 0.33f, 0.65f, 0.37f, 1.02f)
                close()
                moveTo(5f, 9.25f)
                curveToRelative(0f, -0.46f, 0.14f, -0.9f, 0.38f, -1.25f)
                horizontalLineTo(3.25f)
                curveTo(2.56f, 8f, 2f, 8.56f, 2f, 9.25f)
                verticalLineTo(13f)
                arcToRelative(3f, 3f, 0f, false, false, 3.4f, 2.97f)
                curveTo(5.14f, 15.37f, 5f, 14.7f, 5f, 14f)
                verticalLineTo(9.25f)
                close()
                moveToRelative(14f, 5.25f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-3.8f, 0f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-1.15f, 1.14f)
                lineToRelative(-1.15f, -1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.14f, 1.15f)
                lineToRelative(-1.14f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineToRelative(1.15f, -1.14f)
                lineToRelative(1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-1.14f, -1.15f)
                close()
            }
        }.build()
        return _PeopleTeamDelete20!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleTeamDelete20: ImageVector? = null

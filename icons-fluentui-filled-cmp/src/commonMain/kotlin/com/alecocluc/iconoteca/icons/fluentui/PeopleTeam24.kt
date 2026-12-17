package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleTeam24: ImageVector
    get() {
        if (_PeopleTeam24 != null) {
            return _PeopleTeam24!!
        }
        _PeopleTeam24 = ImageVector.Builder(
            name = "PeopleTeam24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.75f, 10f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(4.75f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                verticalLineToRelative(-4.75f)
                curveToRelative(0f, -0.97f, 0.79f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(5.5f)
                close()
                moveToRelative(-7.62f, 0f)
                curveToRelative(-0.35f, 0.42f, -0.57f, 0.95f, -0.62f, 1.53f)
                verticalLineToRelative(4.97f)
                curveToRelative(0f, 0.85f, 0.18f, 1.65f, 0.52f, 2.36f)
                arcTo(4f, 4f, 0f, false, true, 2f, 15f)
                verticalLineToRelative(-3.24f)
                curveToRelative(0f, -0.92f, 0.7f, -1.67f, 1.6f, -1.74f)
                lineToRelative(0.15f, -0.01f)
                horizontalLineToRelative(3.38f)
                close()
                moveToRelative(9.74f, 0f)
                horizontalLineToRelative(3.38f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(15f)
                arcToRelative(4f, 4f, 0f, false, true, -5.03f, 3.87f)
                curveToRelative(0.3f, -0.63f, 0.48f, -1.32f, 0.53f, -2.06f)
                verticalLineToRelative(-5.06f)
                curveToRelative(0f, -0.67f, -0.23f, -1.28f, -0.63f, -1.75f)
                close()
                moveTo(12f, 3f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -6f)
                close()
                moveToRelative(6.5f, 1f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
                moveToRelative(-13f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                close()
            }
        }.build()
        return _PeopleTeam24!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleTeam24: ImageVector? = null

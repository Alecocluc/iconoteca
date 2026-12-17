package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleTeam28: ImageVector
    get() {
        if (_PeopleTeam28 != null) {
            return _PeopleTeam28!!
        }
        _PeopleTeam28 = ImageVector.Builder(
            name = "PeopleTeam28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 11f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(6.75f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -11f, 0f)
                verticalLineToRelative(-6.75f)
                curveToRelative(0f, -0.97f, 0.79f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(7.5f)
                close()
                moveToRelative(-14f, 0f)
                horizontalLineToRelative(4.38f)
                curveToRelative(-0.35f, 0.42f, -0.57f, 0.95f, -0.62f, 1.53f)
                verticalLineToRelative(6.97f)
                curveToRelative(0f, 1.13f, 0.28f, 2.2f, 0.8f, 3.13f)
                arcTo(4.49f, 4.49f, 0f, false, true, 2f, 18.5f)
                verticalLineToRelative(-5.75f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                close()
                moveToRelative(16.12f, 0f)
                horizontalLineToRelative(4.38f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(5.75f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -6.3f, 4.13f)
                lineToRelative(0.06f, -0.1f)
                curveToRelative(0.43f, -0.82f, 0.69f, -1.73f, 0.74f, -2.7f)
                verticalLineToRelative(-7.08f)
                curveToRelative(0f, -0.67f, -0.23f, -1.28f, -0.63f, -1.75f)
                close()
                moveTo(14f, 3f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, -7f)
                close()
                moveToRelative(8f, 1f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -6f)
                close()
                moveTo(6f, 4f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, -6f)
                close()
            }
        }.build()
        return _PeopleTeam28!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleTeam28: ImageVector? = null

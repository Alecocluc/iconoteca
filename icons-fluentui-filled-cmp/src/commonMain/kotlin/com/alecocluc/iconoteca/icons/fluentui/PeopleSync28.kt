package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleSync28: ImageVector
    get() {
        if (_PeopleSync28 != null) {
            return _PeopleSync28!!
        }
        _PeopleSync28 = ImageVector.Builder(
            name = "PeopleSync28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 13f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(14f, -3.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
                moveTo(2f, 17.25f)
                curveTo(2f, 16.01f, 3f, 15f, 4.25f, 15f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.2f, 0f, 0.39f, 0.03f, 0.57f, 0.07f)
                arcToRelative(7.48f, 7.48f, 0f, false, false, -2.07f, 7.35f)
                curveToRelative(-0.98f, 0.36f, -2.2f, 0.58f, -3.75f, 0.58f)
                curveTo(2f, 23f, 2f, 17.75f, 2f, 17.75f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(12f, 3.25f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -13f, 0f)
                close()
                moveToRelative(5.35f, -4.08f)
                arcToRelative(4f, 4f, 0f, false, true, 4.65f, 1.9f)
                verticalLineToRelative(-0.82f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.73f)
                arcToRelative(3f, 3f, 0f, false, false, -4.85f, -0.87f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                arcToRelative(4f, 4f, 0f, false, true, 1.67f, -1.01f)
                close()
                moveToRelative(2.3f, 8.16f)
                arcToRelative(4f, 4f, 0f, false, true, -4.65f, -1.9f)
                verticalLineToRelative(0.82f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.73f)
                arcToRelative(3f, 3f, 0f, false, false, 4.85f, 0.87f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0.7f)
                arcToRelative(4f, 4f, 0f, false, true, -1.67f, 1.01f)
                close()
            }
        }.build()
        return _PeopleSync28!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleSync28: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleLink28: ImageVector
    get() {
        if (_PeopleLink28 != null) {
            return _PeopleLink28!!
        }
        _PeopleLink28 = ImageVector.Builder(
            name = "PeopleLink28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 14f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(14f, -3.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
                moveTo(2f, 18.25f)
                curveTo(2f, 17.01f, 3f, 16f, 4.25f, 16f)
                horizontalLineToRelative(10.08f)
                arcToRelative(4.74f, 4.74f, 0f, false, false, -0.4f, 7.14f)
                curveToRelative(-1.07f, 0.51f, -2.5f, 0.86f, -4.43f, 0.86f)
                curveTo(2f, 24f, 2f, 18.75f, 2f, 18.75f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(15.25f, -0.75f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, 4.5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, 0f, -7.5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(-0.75f, 2.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(22.75f, 22f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, -4.5f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(0.5f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, 0f, 7.5f)
                horizontalLineToRelative(-0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(0.5f)
                close()
            }
        }.build()
        return _PeopleLink28!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleLink28: ImageVector? = null

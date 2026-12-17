package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleList16: ImageVector
    get() {
        if (_PeopleList16 != null) {
            return _PeopleList16!!
        }
        _PeopleList16 = ImageVector.Builder(
            name = "PeopleList16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 9f)
                arcToRelative(2f, 2f, 0f, false, true, 0.56f, 0.08f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.32f, 1.42f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.36f, 0.77f)
                curveTo(7.2f, 13.74f, 6.14f, 14f, 5f, 14f)
                arcToRelative(6.02f, 6.02f, 0f, false, true, -3.09f, -0.77f)
                curveTo(1.1f, 12.73f, 0.5f, 11.97f, 0.5f, 11f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(7f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(0f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(0f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(5f)
                close()
                moveTo(5f, 2.5f)
                arcTo(2.75f, 2.75f, 0f, true, true, 5f, 8f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
                moveToRelative(7f, 1f)
                arcTo(2.25f, 2.25f, 0f, true, true, 12f, 8f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -4.5f)
                close()
            }
        }.build()
        return _PeopleList16!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleList16: ImageVector? = null

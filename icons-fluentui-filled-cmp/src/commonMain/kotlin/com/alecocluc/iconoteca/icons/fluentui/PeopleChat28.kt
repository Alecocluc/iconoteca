package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleChat28: ImageVector
    get() {
        if (_PeopleChat28 != null) {
            return _PeopleChat28!!
        }
        _PeopleChat28 = ImageVector.Builder(
            name = "PeopleChat28",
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
                curveToRelative(0.2f, 0f, 0.4f, 0.03f, 0.58f, 0.07f)
                arcToRelative(7.48f, 7.48f, 0f, false, false, -2.08f, 7.35f)
                curveToRelative(-0.97f, 0.36f, -2.2f, 0.58f, -3.75f, 0.58f)
                curveTo(2f, 23f, 2f, 17.75f, 2f, 17.75f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(25f, 3.25f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -9.64f, 5.69f)
                lineToRelative(-2.72f, 0.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.62f, -0.62f)
                lineToRelative(0.8f, -2.71f)
                arcTo(6.5f, 6.5f, 0f, true, true, 27f, 20.5f)
                close()
                moveTo(18f, 19f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(-0.5f, 2.5f)
                curveToRelative(0f, 0.28f, 0.23f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
            }
        }.build()
        return _PeopleChat28!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleChat28: ImageVector? = null

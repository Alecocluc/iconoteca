package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleChat32: ImageVector
    get() {
        if (_PeopleChat32 != null) {
            return _PeopleChat32!!
        }
        _PeopleChat32 = ImageVector.Builder(
            name = "PeopleChat32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 15f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, 0f, -11f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, 11f)
                close()
                moveTo(23f, 15f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveToRelative(-9f, 9f)
                curveToRelative(0f, -2.71f, 1.2f, -5.14f, 3.1f, -6.8f)
                arcTo(3f, 3f, 0f, false, false, 16f, 17f)
                horizontalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(0.15f)
                reflectiveCurveTo(2f, 26f, 10.5f, 26f)
                curveToRelative(1.44f, 0f, 2.64f, -0.17f, 3.63f, -0.45f)
                arcTo(9.05f, 9.05f, 0f, false, true, 14f, 24f)
                close()
                moveToRelative(9f, 7.5f)
                arcToRelative(7.5f, 7.5f, 0f, true, false, -6.63f, -3.99f)
                lineToRelative(-0.85f, 3.37f)
                curveToRelative(-0.1f, 0.37f, 0.24f, 0.7f, 0.6f, 0.6f)
                lineToRelative(3.37f, -0.85f)
                curveToRelative(1.05f, 0.56f, 2.24f, 0.87f, 3.51f, 0.87f)
                close()
                moveToRelative(-3.5f, -8.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveToRelative(0.75f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _PeopleChat32!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleChat32: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleEdit24: ImageVector
    get() {
        if (_PeopleEdit24 != null) {
            return _PeopleEdit24!!
        }
        _PeopleEdit24 = ImageVector.Builder(
            name = "PeopleEdit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 5.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveTo(4f, 8f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(13f, -0.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(14f, 9f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveTo(2f, 16.25f)
                curveTo(2f, 15.01f, 3f, 14f, 4.25f, 14f)
                horizontalLineToRelative(7.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(0.1f)
                lineToRelative(-1.5f, 1.51f)
                curveToRelative(-0.48f, 0.48f, -0.82f, 1.07f, -0.98f, 1.72f)
                lineToRelative(-0.2f, 0.78f)
                curveTo(10.5f, 20.75f, 9.4f, 21f, 8f, 21f)
                curveToRelative(-2.83f, 0f, -4.39f, -1.03f, -5.2f, -2.2f)
                arcToRelative(4.49f, 4.49f, 0f, false, true, -0.8f, -2.27f)
                verticalLineToRelative(-0.28f)
                close()
                moveToRelative(1.5f, 0.24f)
                verticalLineToRelative(0.1f)
                lineToRelative(0.06f, 0.33f)
                curveToRelative(0.07f, 0.28f, 0.2f, 0.65f, 0.46f, 1.02f)
                curveToRelative(0.5f, 0.71f, 1.56f, 1.56f, 3.98f, 1.56f)
                reflectiveCurveToRelative(3.49f, -0.85f, 3.98f, -1.56f)
                arcToRelative(2.99f, 2.99f, 0f, false, false, 0.52f, -1.43f)
                verticalLineToRelative(-0.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.24f)
                close()
                moveToRelative(15.6f, -3.82f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.35f, 0.35f, -0.6f, 0.78f, -0.7f, 1.25f)
                lineToRelative(-0.47f, 1.83f)
                curveToRelative(-0.2f, 0.8f, 0.53f, 1.52f, 1.32f, 1.32f)
                lineToRelative(1.83f, -0.46f)
                curveToRelative(0.47f, -0.12f, 0.9f, -0.36f, 1.25f, -0.7f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.29f, 2.29f, 0f, false, false, -3.23f, -3.24f)
                close()
            }
        }.build()
        return _PeopleEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleEdit24: ImageVector? = null

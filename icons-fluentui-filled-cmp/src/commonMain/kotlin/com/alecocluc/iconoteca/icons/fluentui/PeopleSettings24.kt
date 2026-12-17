package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleSettings24: ImageVector
    get() {
        if (_PeopleSettings24 != null) {
            return _PeopleSettings24!!
        }
        _PeopleSettings24 = ImageVector.Builder(
            name = "PeopleSettings24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 11f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveToRelative(9f, 0f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 6f)
                close()
                moveTo(4.25f, 13f)
                curveTo(3.01f, 13f, 2f, 14f, 2f, 15.25f)
                verticalLineToRelative(0.25f)
                reflectiveCurveTo(2f, 20f, 8f, 20f)
                arcToRelative(7.9f, 7.9f, 0f, false, false, 3.28f, -0.61f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 1.36f, -6.2f)
                arcToRelative(2.24f, 2.24f, 0f, false, false, -0.89f, -0.19f)
                horizontalLineToRelative(-7.5f)
                close()
                moveToRelative(10.03f, 0.98f)
                arcToRelative(2f, 2f, 0f, false, true, -1.44f, 2.5f)
                lineToRelative(-0.59f, 0.14f)
                arcToRelative(5.73f, 5.73f, 0f, false, false, 0f, 1.8f)
                lineToRelative(0.55f, 0.13f)
                arcToRelative(2f, 2f, 0f, false, true, 1.45f, 2.51f)
                lineToRelative(-0.19f, 0.64f)
                curveToRelative(0.44f, 0.38f, 0.94f, 0.7f, 1.49f, 0.92f)
                lineToRelative(0.49f, -0.52f)
                arcToRelative(2f, 2f, 0f, false, true, 2.9f, 0f)
                lineToRelative(0.5f, 0.52f)
                arcToRelative(5.28f, 5.28f, 0f, false, false, 1.48f, -0.9f)
                lineToRelative(-0.2f, -0.7f)
                arcToRelative(2f, 2f, 0f, false, true, 1.44f, -2.5f)
                lineToRelative(0.59f, -0.14f)
                arcToRelative(5.73f, 5.73f, 0f, false, false, -0.01f, -1.8f)
                lineToRelative(-0.54f, -0.13f)
                arcToRelative(2f, 2f, 0f, false, true, -1.45f, -2.51f)
                lineToRelative(0.19f, -0.63f)
                curveToRelative(-0.44f, -0.39f, -0.94f, -0.7f, -1.49f, -0.93f)
                lineToRelative(-0.49f, 0.52f)
                arcToRelative(2f, 2f, 0f, false, true, -2.9f, 0f)
                lineToRelative(-0.5f, -0.52f)
                curveToRelative(-0.54f, 0.22f, -1.04f, 0.53f, -1.48f, 0.91f)
                lineToRelative(0.2f, 0.69f)
                close()
                moveTo(17.5f, 19f)
                curveToRelative(-0.8f, 0f, -1.45f, -0.67f, -1.45f, -1.5f)
                reflectiveCurveTo(16.7f, 16f, 17.5f, 16f)
                curveToRelative(0.8f, 0f, 1.45f, 0.67f, 1.45f, 1.5f)
                reflectiveCurveTo(18.3f, 19f, 17.5f, 19f)
                close()
            }
        }.build()
        return _PeopleSettings24!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleSettings24: ImageVector? = null

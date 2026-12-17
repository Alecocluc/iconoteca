package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleList24: ImageVector
    get() {
        if (_PeopleList24 != null) {
            return _PeopleList24!!
        }
        _PeopleList24 = ImageVector.Builder(
            name = "PeopleList24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.5f, 8f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveTo(8f, 4f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(7.5f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveTo(17f, 6f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, -6f)
                close()
                moveTo(4.25f, 14f)
                curveTo(3.01f, 14f, 2f, 15f, 2f, 16.25f)
                verticalLineToRelative(0.28f)
                arcToRelative(2.07f, 2.07f, 0f, false, false, 0.01f, 0.2f)
                curveToRelative(0.02f, 0.14f, 0.04f, 0.32f, 0.1f, 0.53f)
                curveToRelative(0.09f, 0.42f, 0.29f, 0.98f, 0.68f, 1.55f)
                curveTo(3.61f, 19.97f, 5.17f, 21f, 8f, 21f)
                curveToRelative(1.82f, 0f, 3.11f, -0.42f, 4.02f, -1.04f)
                curveToRelative(0.07f, -0.37f, 0.25f, -0.7f, 0.5f, -0.96f)
                arcToRelative(1.74f, 1.74f, 0f, false, true, -0.51f, -1.1f)
                lineToRelative(-0.03f, 0.04f)
                curveToRelative(-0.5f, 0.71f, -1.56f, 1.56f, -3.98f, 1.56f)
                reflectiveCurveToRelative(-3.49f, -0.85f, -3.98f, -1.56f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, -0.52f, -1.43f)
                verticalLineToRelative(-0.26f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.1f, 0f, 0.2f, 0.02f, 0.28f, 0.05f)
                arcToRelative(1.76f, 1.76f, 0f, false, true, 0.4f, -1.45f)
                curveToRelative(-0.22f, -0.06f, -0.44f, -0.1f, -0.68f, -0.1f)
                horizontalLineToRelative(-7.5f)
                close()
                moveToRelative(8.28f, 2.5f)
                lineToRelative(-0.03f, 0.03f)
                verticalLineToRelative(-0.06f)
                lineToRelative(0.03f, 0.03f)
                close()
                moveToRelative(1.22f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-7.5f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-7.5f)
                close()
                moveToRelative(0f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-7.5f)
                close()
            }
        }.build()
        return _PeopleList24!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleList24: ImageVector? = null

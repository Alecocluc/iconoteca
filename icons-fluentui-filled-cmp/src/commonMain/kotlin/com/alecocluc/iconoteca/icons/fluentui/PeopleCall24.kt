package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleCall24: ImageVector
    get() {
        if (_PeopleCall24 != null) {
            return _PeopleCall24!!
        }
        _PeopleCall24 = ImageVector.Builder(
            name = "PeopleCall24",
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
                reflectiveCurveToRelative(6f, -4.5f, 6f, -4.5f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-7.5f)
                close()
                moveToRelative(13.94f, 1f)
                lineToRelative(0.48f, -1.21f)
                curveToRelative(0.24f, -0.61f, 0.92f, -0.93f, 1.55f, -0.73f)
                lineToRelative(0.43f, 0.14f)
                curveToRelative(0.72f, 0.24f, 1.32f, 0.8f, 1.35f, 1.57f)
                curveToRelative(0.1f, 3.11f, -2.48f, 7.58f, -5.22f, 9.06f)
                curveToRelative(-0.67f, 0.36f, -1.46f, 0.12f, -2.03f, -0.4f)
                lineToRelative(-0.34f, -0.3f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.14f, -1.7f)
                lineToRelative(0.8f, -1.02f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, 1.22f, -0.42f)
                lineToRelative(1.3f, 0.32f)
                arcToRelative(3.78f, 3.78f, 0f, false, false, 1.77f, -3.08f)
                lineToRelative(-0.92f, -0.96f)
                arcToRelative(1.2f, 1.2f, 0f, false, true, -0.25f, -1.28f)
                close()
            }
        }.build()
        return _PeopleCall24!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCall24: ImageVector? = null

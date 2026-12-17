package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleList20: ImageVector
    get() {
        if (_PeopleList20 != null) {
            return _PeopleList20!!
        }
        _PeopleList20 = ImageVector.Builder(
            name = "PeopleList20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 6.75f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -4.5f, 0f)
                close()
                moveTo(6.75f, 3.5f)
                arcToRelative(3.25f, 3.25f, 0f, true, false, 0f, 6.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0f, -6.5f)
                close()
                moveTo(10f, 11f)
                arcToRelative(2f, 2f, 0f, false, true, 1.08f, 0.32f)
                curveToRelative(-0.27f, 0.2f, -0.46f, 0.5f, -0.54f, 0.84f)
                arcTo(1f, 1f, 0f, false, false, 10f, 12f)
                horizontalLineTo(3.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(0.16f)
                lineToRelative(0.06f, 0.33f)
                curveToRelative(0.07f, 0.27f, 0.2f, 0.64f, 0.45f, 1f)
                curveTo(3.49f, 15.2f, 4.5f, 16f, 6.75f, 16f)
                reflectiveCurveToRelative(3.26f, -0.8f, 3.74f, -1.5f)
                lineToRelative(0.01f, -0.01f)
                verticalLineToRelative(0.01f)
                curveToRelative(0f, 0.38f, 0.14f, 0.73f, 0.38f, 1f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.2f, 0.27f)
                curveTo(9.9f, 16.47f, 8.67f, 17f, 6.76f, 17f)
                curveToRelative(-2.51f, 0f, -3.87f, -0.92f, -4.57f, -1.93f)
                arcToRelative(3.95f, 3.95f, 0f, false, true, -0.68f, -1.99f)
                verticalLineTo(13f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineTo(10f)
                close()
                moveToRelative(3f, -3.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                close()
                moveTo(14.5f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveTo(12f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-6f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-6f)
                close()
            }
        }.build()
        return _PeopleList20!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleList20: ImageVector? = null

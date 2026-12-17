package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleCall20: ImageVector
    get() {
        if (_PeopleCall20 != null) {
            return _PeopleCall20!!
        }
        _PeopleCall20 = ImageVector.Builder(
            name = "PeopleCall20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.75f, 3.5f)
                arcToRelative(2.25f, 2.25f, 0f, true, false, 0f, 4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 0f, -4.5f)
                close()
                moveTo(3.5f, 5.75f)
                arcToRelative(3.25f, 3.25f, 0f, true, true, 6.5f, 0f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -6.5f, 0f)
                close()
                moveToRelative(0f, 4.25f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(12.08f)
                arcToRelative(1.72f, 1.72f, 0f, false, false, 0.01f, 0.18f)
                arcToRelative(3.95f, 3.95f, 0f, false, false, 0.67f, 1.8f)
                curveTo(2.88f, 15.09f, 4.24f, 16f, 6.75f, 16f)
                curveToRelative(2.51f, 0f, 3.87f, -0.92f, 4.57f, -1.93f)
                arcToRelative(3.95f, 3.95f, 0f, false, false, 0.68f, -1.99f)
                verticalLineTo(12f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(3.5f)
                close()
                moveToRelative(-1f, 2.06f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(0.16f)
                lineToRelative(-0.06f, 0.33f)
                curveToRelative(-0.07f, 0.27f, -0.2f, 0.64f, -0.45f, 1f)
                curveTo(10.01f, 14.2f, 9f, 15f, 6.75f, 15f)
                reflectiveCurveToRelative(-3.26f, -0.8f, -3.74f, -1.5f)
                arcToRelative(2.95f, 2.95f, 0f, false, true, -0.5f, -1.42f)
                lineToRelative(-0.01f, -0.02f)
                close()
                moveTo(14.5f, 5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(12f, 6.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
                moveToRelative(3.58f, 5.08f)
                lineToRelative(0.29f, -0.75f)
                arcToRelative(1.32f, 1.32f, 0f, false, true, 1.74f, -0.73f)
                lineToRelative(0.39f, 0.17f)
                curveToRelative(0.47f, 0.2f, 0.86f, 0.57f, 0.94f, 1.06f)
                curveToRelative(0.46f, 2.73f, -1.9f, 6.6f, -4.63f, 7.59f)
                arcToRelative(1.6f, 1.6f, 0f, false, true, -1.44f, -0.25f)
                lineToRelative(-0.35f, -0.23f)
                curveToRelative(-0.6f, -0.41f, -0.7f, -1.24f, -0.2f, -1.79f)
                lineToRelative(0.54f, -0.6f)
                curveToRelative(0.26f, -0.3f, 0.66f, -0.42f, 1.04f, -0.33f)
                lineToRelative(1.22f, 0.29f)
                curveToRelative(0.97f, -0.6f, 1.5f, -1.46f, 1.56f, -2.56f)
                lineToRelative(-0.88f, -0.86f)
                arcToRelative(0.94f, 0.94f, 0f, false, true, -0.22f, -1f)
                close()
            }
        }.build()
        return _PeopleCall20!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleCall20: ImageVector? = null

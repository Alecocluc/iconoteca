package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleEye16: ImageVector
    get() {
        if (_PeopleEye16 != null) {
            return _PeopleEye16!!
        }
        _PeopleEye16 = ImageVector.Builder(
            name = "PeopleEye16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 8f)
                curveToRelative(2.76f, 0f, 4.5f, 2.3f, 4.5f, 3.5f)
                curveToRelative(0f, 1.18f, -1.74f, 3.5f, -4.5f, 3.5f)
                reflectiveCurveTo(7f, 12.7f, 7f, 11.5f)
                curveTo(7f, 10.32f, 8.74f, 8f, 11.5f, 8f)
                close()
                moveToRelative(0.96f, 1.19f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -1.92f, 4.62f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 1.92f, -4.62f)
                close()
                moveTo(7.5f, 8f)
                arcToRelative(2f, 2f, 0f, false, true, 0.61f, 0.1f)
                arcToRelative(5.97f, 5.97f, 0f, false, false, -0.99f, 0.9f)
                horizontalLineTo(2.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                curveToRelative(0f, 0.5f, 0.3f, 1f, 0.93f, 1.38f)
                curveToRelative(0.63f, 0.38f, 1.54f, 0.62f, 2.57f, 0.62f)
                curveToRelative(0.36f, 0f, 0.71f, -0.03f, 1.04f, -0.09f)
                curveToRelative(0.05f, 0.32f, 0.16f, 0.64f, 0.31f, 0.96f)
                curveToRelative(-0.43f, 0.08f, -0.88f, 0.13f, -1.35f, 0.13f)
                arcToRelative(6.02f, 6.02f, 0f, false, true, -3.09f, -0.77f)
                curveTo(1.1f, 11.73f, 0.5f, 10.97f, 0.5f, 10f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(4f, 2f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
                moveTo(5f, 1.5f)
                arcTo(2.75f, 2.75f, 0f, true, true, 5f, 7f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, 0f, -5.5f)
                close()
                moveToRelative(6.73f, 1f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 2.02f, 2.25f)
                verticalLineToRelative(0.23f)
                arcTo(2.25f, 2.25f, 0f, false, true, 11.5f, 7f)
                horizontalLineToRelative(-0.02f)
                lineToRelative(-0.22f, -0.01f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -2f, -2.01f)
                lineToRelative(-0.02f, -0.23f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(0.23f)
                close()
                moveToRelative(-0.23f, 1f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
                moveTo(5f, 2.5f)
                arcTo(1.75f, 1.75f, 0f, true, false, 5f, 6f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, -3.5f)
                close()
            }
        }.build()
        return _PeopleEye16!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleEye16: ImageVector? = null

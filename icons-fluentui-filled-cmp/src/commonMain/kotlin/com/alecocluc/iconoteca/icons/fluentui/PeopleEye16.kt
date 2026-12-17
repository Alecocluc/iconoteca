package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleEye16: ImageVector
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
                arcToRelative(5.97f, 5.97f, 0f, false, false, -1.68f, 1.88f)
                curveToRelative(-0.25f, 0.47f, -0.43f, 1f, -0.43f, 1.52f)
                curveToRelative(0f, 0.44f, 0.13f, 0.91f, 0.35f, 1.37f)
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
                moveToRelative(6.5f, 1f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 0f, 4.5f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -4.5f)
                close()
            }
        }.build()
        return _PeopleEye16!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleEye16: ImageVector? = null

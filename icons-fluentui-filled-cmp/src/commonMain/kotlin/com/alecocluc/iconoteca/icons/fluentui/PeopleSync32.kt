package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleSync32: ImageVector
    get() {
        if (_PeopleSync32 != null) {
            return _PeopleSync32!!
        }
        _PeopleSync32 = ImageVector.Builder(
            name = "PeopleSync32",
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
                arcTo(9.06f, 9.06f, 0f, false, true, 14f, 24f)
                close()
                moveToRelative(16.5f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, -15f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 15f, 0f)
                close()
                moveToRelative(-2.75f, 0f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -6.8f, -1.47f)
                curveToRelative(-0.43f, 0.35f, -0.28f, 0.99f, 0.2f, 1.23f)
                curveToRelative(0.26f, 0.13f, 0.57f, 0.07f, 0.8f, -0.1f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, 4.4f, 0.9f)
                horizontalLineToRelative(-0.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3f)
                close()
                moveToRelative(-2.17f, 2.58f)
                curveToRelative(-0.26f, -0.26f, -0.66f, -0.25f, -0.96f, -0.06f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, -4.22f, -1.02f)
                horizontalLineToRelative(0.85f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-1.19f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 6.52f, 1.67f)
                curveToRelative(0.4f, -0.27f, 0.4f, -0.82f, 0.06f, -1.15f)
                close()
            }
        }.build()
        return _PeopleSync32!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleSync32: ImageVector? = null

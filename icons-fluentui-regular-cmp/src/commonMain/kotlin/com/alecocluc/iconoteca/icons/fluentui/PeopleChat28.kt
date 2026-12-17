package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleChat28: ImageVector
    get() {
        if (_PeopleChat28 != null) {
            return _PeopleChat28!!
        }
        _PeopleChat28 = ImageVector.Builder(
            name = "PeopleChat28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 4f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -9f)
                close()
                moveToRelative(-3f, 4.5f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveTo(20f, 6f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(-2f, 3.5f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveTo(2f, 17.25f)
                curveTo(2f, 16.01f, 3f, 15f, 4.25f, 15f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.2f, 0f, 0.4f, 0.03f, 0.58f, 0.07f)
                curveToRelative(-0.45f, 0.43f, -0.84f, 0.9f, -1.17f, 1.43f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.61f)
                lineToRelative(0.08f, 0.41f)
                curveToRelative(0.09f, 0.35f, 0.26f, 0.81f, 0.61f, 1.28f)
                curveToRelative(0.68f, 0.9f, 2.12f, 1.95f, 5.31f, 1.95f)
                curveToRelative(1.55f, 0f, 2.68f, -0.25f, 3.52f, -0.6f)
                curveToRelative(0.02f, 0.52f, 0.1f, 1.03f, 0.23f, 1.52f)
                curveToRelative(-0.98f, 0.36f, -2.22f, 0.58f, -3.75f, 0.58f)
                curveTo(5.94f, 23f, 4f, 21.8f, 3f, 20.45f)
                arcToRelative(5.09f, 5.09f, 0f, false, true, -1f, -2.67f)
                verticalLineToRelative(-0.53f)
                close()
                moveToRelative(25f, 3.25f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -9.64f, 5.69f)
                lineToRelative(-2.72f, 0.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.62f, -0.62f)
                lineToRelative(0.8f, -2.71f)
                arcTo(6.5f, 6.5f, 0f, true, true, 27f, 20.5f)
                close()
                moveTo(18f, 19f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-5f)
                close()
                moveToRelative(-0.5f, 2.5f)
                curveToRelative(0f, 0.28f, 0.23f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
            }
        }.build()
        return _PeopleChat28!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleChat28: ImageVector? = null

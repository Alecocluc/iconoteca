package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PeopleChat24: ImageVector
    get() {
        if (_PeopleChat24 != null) {
            return _PeopleChat24!!
        }
        _PeopleChat24 = ImageVector.Builder(
            name = "PeopleChat24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 4.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveTo(4f, 7f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(13f, -0.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveTo(14f, 8f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveTo(2f, 15.25f)
                curveTo(2f, 14.01f, 3f, 13f, 4.25f, 13f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.32f, 0f, 0.62f, 0.07f, 0.89f, 0.18f)
                curveToRelative(-0.35f, 0.4f, -0.66f, 0.84f, -0.9f, 1.32f)
                horizontalLineTo(4.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.34f)
                lineToRelative(0.06f, 0.33f)
                curveToRelative(0.07f, 0.28f, 0.2f, 0.65f, 0.46f, 1.02f)
                curveToRelative(0.5f, 0.71f, 1.56f, 1.56f, 3.98f, 1.56f)
                curveToRelative(1.41f, 0f, 2.36f, -0.29f, 3f, -0.67f)
                curveToRelative(0.04f, 0.54f, 0.13f, 1.06f, 0.28f, 1.55f)
                curveToRelative(-0.84f, 0.38f, -1.91f, 0.62f, -3.28f, 0.62f)
                curveToRelative(-2.83f, 0f, -4.39f, -1.03f, -5.2f, -2.2f)
                arcToRelative(4.49f, 4.49f, 0f, false, true, -0.8f, -2.27f)
                verticalLineToRelative(-0.28f)
                close()
                moveTo(17.5f, 23f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -4.81f, -2.83f)
                lineToRelative(-0.67f, 2.19f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.63f, 0.62f)
                lineToRelative(2.18f, -0.67f)
                curveToRelative(0.8f, 0.44f, 1.7f, 0.7f, 2.67f, 0.7f)
                close()
                moveToRelative(-2f, -6f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(2f, 2f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                close()
            }
        }.build()
        return _PeopleChat24!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleChat24: ImageVector? = null

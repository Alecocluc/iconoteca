package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleChat24: ImageVector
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
                moveTo(12f, 7f)
                arcToRelative(4f, 4f, 0f, true, true, -8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(8f, 1f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
                moveTo(2f, 15.25f)
                curveTo(2f, 14.01f, 3f, 13f, 4.25f, 13f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.32f, 0f, 0.62f, 0.07f, 0.89f, 0.18f)
                arcToRelative(6.48f, 6.48f, 0f, false, false, -1.36f, 6.2f)
                arcTo(7.9f, 7.9f, 0f, false, true, 8f, 20f)
                curveToRelative(-6f, 0f, -6f, -4.5f, -6f, -4.5f)
                verticalLineToRelative(-0.25f)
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

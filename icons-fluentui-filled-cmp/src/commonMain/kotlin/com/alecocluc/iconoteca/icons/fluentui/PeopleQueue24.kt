package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleQueue24: ImageVector
    get() {
        if (_PeopleQueue24 != null) {
            return _PeopleQueue24!!
        }
        _PeopleQueue24 = ImageVector.Builder(
            name = "PeopleQueue24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 6f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                close()
                moveToRelative(-5.75f, 4f)
                curveTo(3.78f, 10f, 3f, 10.78f, 3f, 11.75f)
                verticalLineToRelative(4.75f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 9f, 0f)
                verticalLineToRelative(-4.75f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-5.5f)
                close()
                moveToRelative(6.11f, 10.85f)
                arcTo(5.5f, 5.5f, 0f, false, false, 13f, 16.5f)
                verticalLineToRelative(-4.75f)
                curveToRelative(0f, -0.66f, -0.24f, -1.27f, -0.63f, -1.75f)
                horizontalLineToRelative(2.38f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(4.75f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -5.64f, 4.35f)
                close()
                moveTo(11.5f, 6f)
                curveToRelative(0f, 1f, -0.37f, 1.91f, -0.97f, 2.61f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -5.23f)
                curveToRelative(0.6f, 0.7f, 0.97f, 1.62f, 0.97f, 2.62f)
                close()
                moveToRelative(3.86f, 14.85f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 2.14f, -4.35f)
                verticalLineToRelative(-4.75f)
                curveToRelative(0f, -0.66f, -0.24f, -1.27f, -0.63f, -1.75f)
                horizontalLineToRelative(2.38f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(4.75f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -5.64f, 4.35f)
                close()
                moveTo(16f, 6f)
                curveToRelative(0f, 1f, -0.37f, 1.91f, -0.97f, 2.61f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -5.23f)
                curveToRelative(0.6f, 0.7f, 0.97f, 1.62f, 0.97f, 2.62f)
                close()
            }
        }.build()
        return _PeopleQueue24!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleQueue24: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NavigationPerson24: ImageVector
    get() {
        if (_NavigationPerson24 != null) {
            return _NavigationPerson24!!
        }
        _NavigationPerson24 = ImageVector.Builder(
            name = "NavigationPerson24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 18f)
                horizontalLineToRelative(14.3f)
                horizontalLineToRelative(-0.28f)
                curveToRelative(-1.07f, 0f, -2f, 0.6f, -2.46f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(0.1f)
                close()
                moveToRelative(0f, -5f)
                horizontalLineToRelative(14.3f)
                arcToRelative(3.49f, 3.49f, 0f, false, true, 4.7f, -0.18f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.5f, -1.32f)
                horizontalLineTo(2.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, 1.5f)
                close()
                moveToRelative(0f, -8f)
                horizontalLineToRelative(18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.49f)
                horizontalLineToRelative(0.1f)
                close()
                moveTo(22f, 15.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(2f, 5.38f)
                curveToRelative(0f, 1.55f, -1.29f, 3.12f, -4.5f, 3.12f)
                reflectiveCurveTo(15f, 22.44f, 15f, 20.87f)
                verticalLineToRelative(-0.1f)
                curveToRelative(0f, -0.98f, 0.8f, -1.77f, 1.77f, -1.77f)
                horizontalLineToRelative(5.46f)
                curveToRelative(0.98f, 0f, 1.77f, 0.8f, 1.77f, 1.77f)
                verticalLineToRelative(0.1f)
                close()
            }
        }.build()
        return _NavigationPerson24!!
    }

@Suppress("ObjectPropertyName")
private var _NavigationPerson24: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NavigationBriefcase24: ImageVector
    get() {
        if (_NavigationBriefcase24 != null) {
            return _NavigationBriefcase24!!
        }
        _NavigationBriefcase24 = ImageVector.Builder(
            name = "NavigationBriefcase24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.75f, 18f)
                horizontalLineTo(12f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(0.1f)
                close()
                moveToRelative(0f, -5f)
                horizontalLineTo(14.1f)
                curveToRelative(0.18f, -0.61f, 0.56f, -1.14f, 1.06f, -1.5f)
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
                moveTo(15f, 15f)
                verticalLineToRelative(-1.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(15f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(0.5f)
                close()
                moveToRelative(1.5f, -1.25f)
                verticalLineTo(15f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-1.25f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                close()
            }
        }.build()
        return _NavigationBriefcase24!!
    }

@Suppress("ObjectPropertyName")
private var _NavigationBriefcase24: ImageVector? = null

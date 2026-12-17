package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NavigationBriefcase24: ImageVector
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
                moveTo(3f, 17f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.12f, -2f)
                horizontalLineTo(3f)
                close()
                moveToRelative(13.75f, -6f)
                horizontalLineToRelative(0.34f)
                horizontalLineTo(2.88f)
                arcTo(1f, 1f, 0f, false, false, 3f, 13f)
                horizontalLineToRelative(11.1f)
                curveToRelative(0.33f, -1.15f, 1.4f, -2f, 2.65f, -2f)
                close()
                moveTo(21f, 5f)
                horizontalLineTo(2.88f)
                arcTo(1f, 1f, 0f, false, false, 3f, 7f)
                horizontalLineToRelative(18.12f)
                arcTo(1f, 1f, 0f, false, false, 21f, 5f)
                close()
                moveToRelative(-6f, 10f)
                horizontalLineToRelative(-0.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(8f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(22f)
                verticalLineToRelative(-1.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-3.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(15f)
                close()
                moveToRelative(1.5f, -1.25f)
                curveToRelative(0f, -0.14f, 0.11f, -0.25f, 0.25f, -0.25f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.14f, 0f, 0.25f, 0.11f, 0.25f, 0.25f)
                verticalLineTo(15f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-1.25f)
                close()
            }
        }.build()
        return _NavigationBriefcase24!!
    }

@Suppress("ObjectPropertyName")
private var _NavigationBriefcase24: ImageVector? = null

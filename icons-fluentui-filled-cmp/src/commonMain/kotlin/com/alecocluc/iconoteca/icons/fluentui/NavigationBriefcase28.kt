package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.NavigationBriefcase28: ImageVector
    get() {
        if (_NavigationBriefcase28 != null) {
            return _NavigationBriefcase28!!
        }
        _NavigationBriefcase28 = ImageVector.Builder(
            name = "NavigationBriefcase28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 6f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(22f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(0f, 16f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(11f)
                verticalLineToRelative(2f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(21.25f, -8f)
                curveToRelative(0.83f, 0f, 1.57f, 0.37f, 2.08f, 0.95f)
                arcTo(1f, 1f, 0f, false, false, 25f, 13f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(14.63f)
                curveToRelative(0.5f, -0.61f, 1.27f, -1f, 2.12f, -1f)
                horizontalLineToRelative(3.5f)
                close()
                moveTo(18f, 16.75f)
                verticalLineTo(18f)
                horizontalLineToRelative(-1.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(9.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-6.5f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(25f)
                verticalLineToRelative(-1.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-3.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                close()
                moveToRelative(1.75f, -0.25f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.14f, 0f, 0.25f, 0.11f, 0.25f, 0.25f)
                verticalLineTo(18f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(-1.25f)
                curveToRelative(0f, -0.14f, 0.11f, -0.25f, 0.25f, -0.25f)
                close()
            }
        }.build()
        return _NavigationBriefcase28!!
    }

@Suppress("ObjectPropertyName")
private var _NavigationBriefcase28: ImageVector? = null

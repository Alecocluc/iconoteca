package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Briefcase12: ImageVector
    get() {
        if (_Briefcase12 != null) {
            return _Briefcase12!!
        }
        _Briefcase12 = ImageVector.Builder(
            name = "Briefcase12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 3f)
                verticalLineToRelative(-0.75f)
                curveTo(4f, 1.56f, 4.56f, 1f, 5.25f, 1f)
                horizontalLineToRelative(1.5f)
                curveTo(7.44f, 1f, 8f, 1.56f, 8f, 2.25f)
                verticalLineTo(3f)
                horizontalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(1f)
                close()
                moveToRelative(1f, -0.75f)
                verticalLineTo(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-0.75f)
                arcTo(0.25f, 0.25f, 0f, false, false, 6.75f, 2f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                close()
                moveTo(3f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(0.5f)
                curveTo(2f, 6.33f, 2.67f, 7f, 3.5f, 7f)
                horizontalLineTo(5f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(1f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(3f)
                close()
                moveToRelative(5.5f, 4f)
                horizontalLineTo(7f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(8f)
                horizontalLineTo(3.5f)
                curveToRelative(-0.56f, 0f, -1.08f, -0.19f, -1.5f, -0.5f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(7.5f)
                curveToRelative(-0.42f, 0.31f, -0.94f, 0.5f, -1.5f, 0.5f)
                close()
            }
        }.build()
        return _Briefcase12!!
    }

@Suppress("ObjectPropertyName")
private var _Briefcase12: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Briefcase12: ImageVector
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
                moveTo(11f, 9f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(7.23f)
                curveToRelative(0.53f, 0.48f, 1.23f, 0.77f, 2f, 0.77f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(2f)
                curveToRelative(0.77f, 0f, 1.47f, -0.3f, 2f, -0.77f)
                verticalLineTo(9f)
                close()
                moveTo(6.88f, 1f)
                curveTo(7.5f, 1.08f, 8f, 1.6f, 8f, 2.26f)
                verticalLineTo(3f)
                horizontalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                horizontalLineTo(7f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(7f)
                horizontalLineTo(3f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-0.75f)
                curveTo(4f, 1.56f, 4.56f, 1f, 5.25f, 1f)
                horizontalLineToRelative(1.63f)
                close()
                moveTo(5.25f, 2f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineTo(3f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-0.75f)
                arcTo(0.25f, 0.25f, 0f, false, false, 6.8f, 2f)
                horizontalLineTo(5.25f)
                close()
            }
        }.build()
        return _Briefcase12!!
    }

@Suppress("ObjectPropertyName")
private var _Briefcase12: ImageVector? = null

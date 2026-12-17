package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Briefcase48: ImageVector
    get() {
        if (_Briefcase48 != null) {
            return _Briefcase48!!
        }
        _Briefcase48 = ImageVector.Builder(
            name = "Briefcase48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(44f, 34.75f)
                curveTo(44f, 38.2f, 41.2f, 41f, 37.75f, 41f)
                horizontalLineToRelative(-27.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 4f, 34.75f)
                verticalLineTo(23.37f)
                arcTo(8.72f, 8.72f, 0f, false, false, 10.25f, 26f)
                horizontalLineTo(20f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(9.75f)
                curveToRelative(2.45f, 0f, 4.66f, -1f, 6.25f, -2.63f)
                verticalLineToRelative(11.38f)
                close()
                moveTo(27.75f, 4f)
                curveTo(30.1f, 4f, 32f, 5.9f, 32f, 8.25f)
                verticalLineTo(11f)
                horizontalLineToRelative(5.75f)
                arcToRelative(6.25f, 6.25f, 0f, true, true, 0f, 12.5f)
                horizontalLineTo(28f)
                verticalLineTo(23f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(-9.75f)
                arcToRelative(6.25f, 6.25f, 0f, true, true, 0f, -12.5f)
                horizontalLineTo(16f)
                verticalLineTo(8.25f)
                curveTo(16f, 5.9f, 17.9f, 4f, 20.25f, 4f)
                horizontalLineToRelative(7.5f)
                close()
                moveToRelative(-7.5f, 2.5f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(11f)
                horizontalLineToRelative(11f)
                verticalLineTo(8.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-7.5f)
                close()
            }
        }.build()
        return _Briefcase48!!
    }

@Suppress("ObjectPropertyName")
private var _Briefcase48: ImageVector? = null

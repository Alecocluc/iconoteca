package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Briefcase28: ImageVector
    get() {
        if (_Briefcase28 != null) {
            return _Briefcase28!!
        }
        _Briefcase28 = ImageVector.Builder(
            name = "Briefcase28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26f, 21.25f)
                arcTo(3.75f, 3.75f, 0f, false, true, 22.25f, 25f)
                horizontalLineTo(5.75f)
                arcTo(3.75f, 3.75f, 0f, false, true, 2f, 21.25f)
                verticalLineToRelative(-6.83f)
                arcTo(5.23f, 5.23f, 0f, false, false, 5.75f, 16f)
                horizontalLineToRelative(5.75f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(16f)
                horizontalLineToRelative(5.75f)
                curveToRelative(1.47f, 0f, 2.8f, -0.6f, 3.75f, -1.58f)
                verticalLineToRelative(6.83f)
                close()
                moveTo(16.25f, 2.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineTo(7f)
                horizontalLineToRelative(3.75f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 0f, 7.5f)
                horizontalLineTo(16.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                horizontalLineTo(5.75f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, 0f, -7.5f)
                horizontalLineTo(9.5f)
                verticalLineTo(4.75f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(4.5f)
                close()
                moveTo(11.75f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(7f)
                horizontalLineToRelative(6f)
                verticalLineTo(4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-4.5f)
                close()
            }
        }.build()
        return _Briefcase28!!
    }

@Suppress("ObjectPropertyName")
private var _Briefcase28: ImageVector? = null

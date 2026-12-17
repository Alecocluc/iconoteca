package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Briefcase32: ImageVector
    get() {
        if (_Briefcase32 != null) {
            return _Briefcase32!!
        }
        _Briefcase32 = ImageVector.Builder(
            name = "Briefcase32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 3f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(3.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, 4.5f)
                verticalLineToRelative(11f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.5f, 4.5f)
                horizontalLineToRelative(-19f)
                arcTo(4.5f, 4.5f, 0f, false, true, 2f, 23.5f)
                verticalLineToRelative(-11f)
                arcTo(4.5f, 4.5f, 0f, false, true, 6.5f, 8f)
                horizontalLineTo(10f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(6f)
                close()
                moveToRelative(9f, 15.24f)
                curveToRelative(-0.72f, 0.48f, -1.57f, 0.76f, -2.5f, 0.76f)
                horizontalLineTo(19f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineTo(19f)
                horizontalLineTo(6.5f)
                curveToRelative(-0.93f, 0f, -1.78f, -0.28f, -2.5f, -0.76f)
                verticalLineToRelative(5.26f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 26f)
                horizontalLineToRelative(19f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-5.26f)
                close()
                moveTo(6.5f, 10f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4f, 12.5f)
                verticalLineToRelative(2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6.5f, 17f)
                horizontalLineTo(13f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(6.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineToRelative(-2f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.5f, -2.5f)
                horizontalLineToRelative(-19f)
                close()
                moveTo(13f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(8f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-6f)
                close()
            }
        }.build()
        return _Briefcase32!!
    }

@Suppress("ObjectPropertyName")
private var _Briefcase32: ImageVector? = null

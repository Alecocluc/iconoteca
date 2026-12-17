package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Ruler24: ImageVector
    get() {
        if (_Ruler24 != null) {
            return _Ruler24!!
        }
        _Ruler24 = ImageVector.Builder(
            name = "Ruler24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.25f, 2f)
                curveTo(8.01f, 2f, 7f, 3f, 7f, 4.25f)
                verticalLineToRelative(15.5f)
                curveTo(7f, 20.99f, 8f, 22f, 9.25f, 22f)
                horizontalLineToRelative(5.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(4.25f)
                curveTo(17f, 3.01f, 16f, 2f, 14.75f, 2f)
                horizontalLineToRelative(-5.5f)
                close()
                moveTo(8.5f, 19f)
                horizontalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(8.5f)
                verticalLineTo(16f)
                horizontalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(-1.75f)
                horizontalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(8.5f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(8.5f)
                verticalLineTo(6.5f)
                horizontalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(8.5f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(5.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-5.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(19f)
                close()
            }
        }.build()
        return _Ruler24!!
    }

@Suppress("ObjectPropertyName")
private var _Ruler24: ImageVector? = null

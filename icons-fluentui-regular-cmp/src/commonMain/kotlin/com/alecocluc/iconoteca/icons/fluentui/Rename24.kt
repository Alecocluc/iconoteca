package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Rename24: ImageVector
    get() {
        if (_Rename24 != null) {
            return _Rename24!!
        }
        _Rename24 = ImageVector.Builder(
            name = "Rename24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.75f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineTo(12.5f)
                verticalLineToRelative(17f)
                horizontalLineToRelative(1.25f)
                curveToRelative(0.37f, 0f, 0.69f, 0.28f, 0.74f, 0.65f)
                verticalLineToRelative(0.1f)
                curveToRelative(0f, 0.38f, -0.28f, 0.7f, -0.64f, 0.74f)
                lineToRelative(-0.1f, 0.01f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineTo(11f)
                verticalLineToRelative(-17f)
                horizontalLineTo(9.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.65f)
                lineTo(9f, 2.75f)
                curveToRelative(0f, -0.38f, 0.28f, -0.7f, 0.65f, -0.74f)
                lineToRelative(0.1f, -0.01f)
                horizontalLineToRelative(4f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(8.5f, 3f)
                curveToRelative(1.79f, 0f, 3.24f, 1.45f, 3.25f, 3.25f)
                verticalLineToRelative(7.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 18.44f, 19f)
                horizontalLineTo(13.5f)
                verticalLineToRelative(-1.5f)
                horizontalLineToRelative(4.8f)
                curveToRelative(0.94f, -0.03f, 1.7f, -0.8f, 1.69f, -1.75f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -0.97f, -0.79f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(13.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(4.74f)
                close()
                moveTo(10f, 5f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(5.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineTo(10f)
                verticalLineTo(19f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 15.75f)
                verticalLineToRelative(-7.5f)
                curveTo(2f, 6.45f, 3.46f, 5f, 5.25f, 5f)
                horizontalLineTo(10f)
                close()
            }
        }.build()
        return _Rename24!!
    }

@Suppress("ObjectPropertyName")
private var _Rename24: ImageVector? = null

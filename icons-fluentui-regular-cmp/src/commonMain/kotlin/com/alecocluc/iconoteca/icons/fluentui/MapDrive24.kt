package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MapDrive24: ImageVector
    get() {
        if (_MapDrive24 != null) {
            return _MapDrive24!!
        }
        _MapDrive24 = ImageVector.Builder(
            name = "MapDrive24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveTo(4.25f, 3f)
                curveTo(3.01f, 3f, 2f, 4f, 2f, 5.25f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(8.5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineTo(16f)
                horizontalLineTo(7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.75f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(7f)
                verticalLineToRelative(1.25f)
                curveToRelative(0f, 0.42f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.33f, 0.75f, -0.75f)
                verticalLineTo(19f)
                horizontalLineToRelative(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(17f)
                verticalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(14.5f)
                verticalLineToRelative(-2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(8.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-5f)
                curveTo(22f, 4.01f, 21f, 3f, 19.75f, 3f)
                horizontalLineTo(4.25f)
                close()
                moveTo(3.5f, 5.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(15.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(-17f)
                verticalLineTo(5.25f)
                close()
                moveTo(11f, 14.5f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 0.42f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(1.75f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(1.75f)
                curveToRelative(0.41f, 0f, 0.75f, -0.33f, 0.75f, -0.75f)
                verticalLineTo(14.5f)
                close()
            }
        }.build()
        return _MapDrive24!!
    }

@Suppress("ObjectPropertyName")
private var _MapDrive24: ImageVector? = null

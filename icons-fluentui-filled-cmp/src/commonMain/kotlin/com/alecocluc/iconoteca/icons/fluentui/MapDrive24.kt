package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MapDrive24: ImageVector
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
                moveTo(2f, 5.25f)
                curveTo(2f, 4.01f, 3f, 3f, 4.25f, 3f)
                horizontalLineToRelative(15.5f)
                curveTo(20.99f, 3f, 22f, 4f, 22f, 5.25f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-8.5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(1f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(16f)
                horizontalLineToRelative(1.75f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(0.75f)
                horizontalLineToRelative(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(17f)
                verticalLineToRelative(1.25f)
                curveToRelative(0f, 0.42f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(19f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineTo(7f)
                verticalLineToRelative(-0.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(-2.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-5f)
                close()
                moveTo(18f, 8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _MapDrive24!!
    }

@Suppress("ObjectPropertyName")
private var _MapDrive24: ImageVector? = null

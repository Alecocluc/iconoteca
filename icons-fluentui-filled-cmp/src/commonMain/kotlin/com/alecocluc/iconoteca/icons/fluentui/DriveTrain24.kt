package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DriveTrain24: ImageVector
    get() {
        if (_DriveTrain24 != null) {
            return _DriveTrain24!!
        }
        _DriveTrain24 = ImageVector.Builder(
            name = "DriveTrain24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2.06f)
                arcToRelative(2f, 2f, 0f, false, true, 3.88f, 0f)
                horizontalLineTo(16f)
                verticalLineToRelative(-1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                verticalLineTo(8f)
                horizontalLineToRelative(-2.27f)
                arcToRelative(2f, 2f, 0f, false, true, -0.98f, 0.85f)
                verticalLineToRelative(6.3f)
                arcToRelative(2f, 2f, 0f, false, true, 0.98f, 0.85f)
                horizontalLineTo(16f)
                verticalLineToRelative(-0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(-2.06f)
                arcToRelative(2f, 2f, 0f, false, true, -3.88f, 0f)
                horizontalLineTo(8f)
                verticalLineToRelative(1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineToRelative(0.5f)
                horizontalLineToRelative(2.27f)
                arcToRelative(2f, 2f, 0f, false, true, 0.98f, -0.85f)
                verticalLineToRelative(-6.3f)
                arcToRelative(2f, 2f, 0f, false, true, -0.98f, -0.85f)
                horizontalLineTo(8f)
                verticalLineToRelative(0.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _DriveTrain24!!
    }

@Suppress("ObjectPropertyName")
private var _DriveTrain24: ImageVector? = null

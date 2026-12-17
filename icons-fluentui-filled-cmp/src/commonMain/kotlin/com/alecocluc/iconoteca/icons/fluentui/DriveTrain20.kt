package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DriveTrain20: ImageVector
    get() {
        if (_DriveTrain20 != null) {
            return _DriveTrain20!!
        }
        _DriveTrain20 = ImageVector.Builder(
            name = "DriveTrain20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-1.59f)
                arcTo(1.5f, 1.5f, 0f, false, false, 8.6f, 5f)
                horizontalLineTo(7f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(1.59f)
                curveToRelative(0.15f, 0.43f, 0.48f, 0.76f, 0.91f, 0.91f)
                verticalLineToRelative(6.18f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.91f, 0.91f)
                horizontalLineTo(7f)
                verticalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineToRelative(-1f)
                horizontalLineToRelative(1.59f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.82f, 0f)
                horizontalLineTo(13f)
                verticalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(2f, 2f, 0f, true, false, -4f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-1.59f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.91f, -0.91f)
                verticalLineTo(6.9f)
                curveToRelative(0.43f, -0.15f, 0.76f, -0.48f, 0.91f, -0.91f)
                horizontalLineTo(13f)
                verticalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, true, false, 4f, 0f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                close()
            }
        }.build()
        return _DriveTrain20!!
    }

@Suppress("ObjectPropertyName")
private var _DriveTrain20: ImageVector? = null

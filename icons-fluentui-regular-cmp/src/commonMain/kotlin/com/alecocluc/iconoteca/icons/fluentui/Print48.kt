package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Print48: ImageVector
    get() {
        if (_Print48 != null) {
            return _Print48!!
        }
        _Print48 = ImageVector.Builder(
            name = "Print48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.25f, 8f)
                horizontalLineToRelative(15.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.24f, 3.07f)
                lineToRelative(0.01f, 0.18f)
                verticalLineTo(14f)
                horizontalLineToRelative(1.75f)
                curveToRelative(2.9f, 0f, 5.25f, 2.35f, 5.25f, 5.25f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(35f)
                verticalLineToRelative(1.75f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-15.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 13f, 37.75f)
                verticalLineTo(36f)
                horizontalLineTo(9.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 6f, 32.75f)
                verticalLineToRelative(-13.5f)
                curveTo(6f, 16.35f, 8.35f, 14f, 11.25f, 14f)
                horizontalLineTo(13f)
                verticalLineToRelative(-2.75f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3.07f, -3.24f)
                lineToRelative(0.18f, -0.01f)
                close()
                moveToRelative(15.5f, 20.5f)
                horizontalLineToRelative(-15.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(15.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                close()
                moveToRelative(5f, -12f)
                horizontalLineToRelative(-25.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.75f, 2.75f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineTo(13f)
                verticalLineToRelative(-4.25f)
                curveToRelative(0f, -1.8f, 1.46f, -3.25f, 3.25f, -3.25f)
                horizontalLineToRelative(15.5f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(4.25f)
                horizontalLineToRelative(3.75f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineToRelative(-13.5f)
                arcToRelative(2.75f, 2.75f, 0f, false, false, -2.75f, -2.75f)
                close()
                moveToRelative(-5f, -6f)
                horizontalLineToRelative(-15.5f)
                curveToRelative(-0.38f, 0f, -0.7f, 0.28f, -0.74f, 0.65f)
                lineToRelative(-0.01f, 0.1f)
                verticalLineTo(14f)
                horizontalLineToRelative(17f)
                verticalLineToRelative(-2.75f)
                curveToRelative(0f, -0.38f, -0.28f, -0.7f, -0.65f, -0.74f)
                lineToRelative(-0.1f, -0.01f)
                close()
            }
        }.build()
        return _Print48!!
    }

@Suppress("ObjectPropertyName")
private var _Print48: ImageVector? = null

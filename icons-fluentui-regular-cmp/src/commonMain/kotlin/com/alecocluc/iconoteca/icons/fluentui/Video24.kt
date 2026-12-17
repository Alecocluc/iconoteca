package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Video24: ImageVector
    get() {
        if (_Video24 != null) {
            return _Video24!!
        }
        _Video24 = ImageVector.Builder(
            name = "Video24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 8.25f)
                verticalLineToRelative(7.5f)
                curveTo(2f, 17.55f, 3.46f, 19f, 5.25f, 19f)
                horizontalLineToRelative(7.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineToRelative(-0.31f)
                lineToRelative(3.26f, 2.25f)
                curveToRelative(1.16f, 0.8f, 2.74f, -0.03f, 2.74f, -1.44f)
                verticalLineToRelative(-8.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.74f, -1.44f)
                lineTo(16f, 8.56f)
                verticalLineToRelative(-0.31f)
                curveTo(16f, 6.45f, 14.54f, 5f, 12.75f, 5f)
                horizontalLineToRelative(-7.5f)
                close()
                moveTo(16f, 10.38f)
                lineToRelative(4.11f, -2.83f)
                curveToRelative(0.17f, -0.12f, 0.4f, 0f, 0.4f, 0.2f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 0.2f, -0.23f, 0.32f, -0.4f, 0.2f)
                lineTo(16f, 13.62f)
                verticalLineToRelative(-3.24f)
                close()
                moveTo(3.5f, 8.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-7.5f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineToRelative(-7.5f)
                close()
            }
        }.build()
        return _Video24!!
    }

@Suppress("ObjectPropertyName")
private var _Video24: ImageVector? = null

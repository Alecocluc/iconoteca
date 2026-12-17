package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Video28: ImageVector
    get() {
        if (_Video28 != null) {
            return _Video28!!
        }
        _Video28 = ImageVector.Builder(
            name = "Video28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 6f)
                arcTo(3.75f, 3.75f, 0f, false, false, 2f, 9.75f)
                verticalLineToRelative(8.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5.75f, 22f)
                horizontalLineToRelative(9.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 19f, 18.25f)
                verticalLineToRelative(-0.5f)
                lineToRelative(4.25f, 2.93f)
                curveToRelative(1.16f, 0.8f, 2.75f, -0.03f, 2.75f, -1.44f)
                verticalLineTo(8.75f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, -2.75f, -1.44f)
                lineTo(19f, 10.25f)
                verticalLineToRelative(-0.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 15.25f, 6f)
                horizontalLineToRelative(-9.5f)
                close()
                moveTo(19f, 12.07f)
                lineToRelative(5.1f, -3.52f)
                curveToRelative(0.17f, -0.12f, 0.4f, 0f, 0.4f, 0.2f)
                verticalLineToRelative(10.5f)
                curveToRelative(0f, 0.2f, -0.23f, 0.31f, -0.4f, 0.2f)
                lineTo(19f, 15.92f)
                verticalLineToRelative(-3.85f)
                close()
                moveTo(3.5f, 9.75f)
                curveToRelative(0f, -1.24f, 1f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(9.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(8.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-9.5f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineToRelative(-8.5f)
                close()
            }
        }.build()
        return _Video28!!
    }

@Suppress("ObjectPropertyName")
private var _Video28: ImageVector? = null

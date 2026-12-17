package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Video48: ImageVector
    get() {
        if (_Video48 != null) {
            return _Video48!!
        }
        _Video48 = ImageVector.Builder(
            name = "Video48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.25f, 10f)
                arcTo(6.25f, 6.25f, 0f, false, false, 4f, 16.25f)
                verticalLineToRelative(15.5f)
                curveTo(4f, 35.2f, 6.8f, 38f, 10.25f, 38f)
                horizontalLineToRelative(15.5f)
                curveTo(29.2f, 38f, 32f, 35.2f, 32f, 31.75f)
                verticalLineToRelative(-1.1f)
                lineToRelative(6.9f, 4.77f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 5.1f, -2.68f)
                verticalLineTo(15.26f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, -5.1f, -2.68f)
                lineTo(32f, 17.35f)
                verticalLineToRelative(-1.1f)
                curveTo(32f, 12.8f, 29.2f, 10f, 25.75f, 10f)
                horizontalLineToRelative(-15.5f)
                close()
                moveTo(32f, 20.39f)
                lineToRelative(8.33f, -5.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.17f, 0.62f)
                verticalLineToRelative(17.48f)
                curveToRelative(0f, 0.6f, -0.68f, 0.96f, -1.17f, 0.62f)
                lineTo(32f, 27.61f)
                verticalLineTo(20.4f)
                close()
                moveTo(6.5f, 16.25f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, -3.75f)
                horizontalLineToRelative(15.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, 3.75f, 3.75f)
                verticalLineToRelative(15.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, 3.75f)
                horizontalLineToRelative(-15.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -3.75f, -3.75f)
                verticalLineToRelative(-15.5f)
                close()
            }
        }.build()
        return _Video48!!
    }

@Suppress("ObjectPropertyName")
private var _Video48: ImageVector? = null

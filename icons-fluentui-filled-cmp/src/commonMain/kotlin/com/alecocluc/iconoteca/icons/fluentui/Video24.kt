package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Video24: ImageVector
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
                moveTo(2f, 8.25f)
                curveTo(2f, 6.45f, 3.46f, 5f, 5.25f, 5f)
                horizontalLineToRelative(6.5f)
                curveTo(13.55f, 5f, 15f, 6.46f, 15f, 8.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-6.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 15.75f)
                verticalLineToRelative(-7.5f)
                close()
                moveToRelative(17.26f, 9.44f)
                lineTo(16f, 15.44f)
                verticalLineTo(8.56f)
                lineToRelative(3.26f, -2.25f)
                curveToRelative(1.16f, -0.8f, 2.74f, 0.03f, 2.74f, 1.44f)
                verticalLineToRelative(8.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.74f, 1.44f)
                close()
            }
        }.build()
        return _Video24!!
    }

@Suppress("ObjectPropertyName")
private var _Video24: ImageVector? = null

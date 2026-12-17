package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DatabaseCheckmark16: ImageVector
    get() {
        if (_DatabaseCheckmark16 != null) {
            return _DatabaseCheckmark16!!
        }
        _DatabaseCheckmark16 = ImageVector.Builder(
            name = "DatabaseCheckmark16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 6f)
                curveToRelative(2.76f, 0f, 5f, -1.12f, 5f, -2.5f)
                reflectiveCurveTo(10.76f, 1f, 8f, 1f)
                reflectiveCurveTo(3f, 2.12f, 3f, 3.5f)
                reflectiveCurveTo(5.24f, 6f, 8f, 6f)
                close()
                moveToRelative(-5f, -0.51f)
                verticalLineToRelative(7.01f)
                curveToRelative(0f, 1.3f, 1.77f, 2.3f, 4.24f, 2.47f)
                arcTo(5.48f, 5.48f, 0f, false, true, 8.34f, 7f)
                lineTo(8f, 7f)
                curveToRelative(-2.14f, 0f, -3.94f, -0.59f, -5f, -1.51f)
                close()
                moveToRelative(13f, 6.01f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.15f, -1.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-2.65f, 2.64f)
                lineToRelative(-0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _DatabaseCheckmark16!!
    }

@Suppress("ObjectPropertyName")
private var _DatabaseCheckmark16: ImageVector? = null

package com.alecocluc.iconoteca.icons.bootstrap

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Bootstrap.Fill.HouseDoor: ImageVector
    get() {
        if (_HouseDoor != null) {
            return _HouseDoor!!
        }
        _HouseDoor = ImageVector.Builder(
            name = "HouseDoor",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 14.5f)
                verticalLineToRelative(-3.505f)
                curveToRelative(0f, -0.245f, 0.25f, -0.495f, 0.5f, -0.495f)
                horizontalLineToRelative(2f)
                curveToRelative(0.25f, 0f, 0.5f, 0.25f, 0.5f, 0.5f)
                verticalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, 0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.146f, -0.354f)
                lineTo(13f, 5.793f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(1.293f)
                lineTo(8.354f, 1.146f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.708f, 0f)
                lineToRelative(-6f, 6f)
                arcTo(0.5f, 0.5f, 0f, false, false, 1.5f, 7.5f)
                verticalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, 0.5f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
            }
        }.build()
        return _HouseDoor!!
    }

@Suppress("ObjectPropertyName")
private var _HouseDoor: ImageVector? = null

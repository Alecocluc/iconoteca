package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LocationAdd24: ImageVector
    get() {
        if (_LocationAdd24 != null) {
            return _LocationAdd24!!
        }
        _LocationAdd24 = ImageVector.Builder(
            name = "LocationAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16.97f, 18.06f)
                lineToRelative(1.19f, -1.18f)
                arcToRelative(8.7f, 8.7f, 0f, true, false, -12.32f, 0f)
                lineToRelative(1.1f, 1.1f)
                lineToRelative(3.5f, 3.39f)
                curveToRelative(0.87f, 0.84f, 2.25f, 0.84f, 3.12f, 0f)
                lineToRelative(3.41f, -3.31f)
                close()
                moveTo(12f, 7f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineTo(10f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                verticalLineToRelative(2.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(11.5f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(2.5f)
                verticalLineTo(7.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _LocationAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _LocationAdd24: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LocationArrowUp16: ImageVector
    get() {
        if (_LocationArrowUp16 != null) {
            return _LocationArrowUp16!!
        }
        _LocationArrowUp16 = ImageVector.Builder(
            name = "LocationArrowUp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.16f, 14.56f)
                curveTo(10.9f, 13.02f, 14f, 9.87f, 14f, 7f)
                arcTo(6f, 6f, 0f, false, false, 2f, 7f)
                curveToRelative(0f, 2.87f, 3.1f, 6.02f, 4.84f, 7.56f)
                curveToRelative(0.67f, 0.59f, 1.65f, 0.59f, 2.32f, 0f)
                close()
                moveTo(8f, 2f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, 5f)
                curveToRelative(0f, 1.1f, -0.61f, 2.4f, -1.57f, 3.68f)
                arcToRelative(21.38f, 21.38f, 0f, false, true, -2.93f, 3.13f)
                arcToRelative(0.74f, 0.74f, 0f, false, true, -1f, 0f)
                curveToRelative(-0.84f, -0.75f, -2f, -1.87f, -2.93f, -3.13f)
                curveTo(3.61f, 9.4f, 3f, 8.11f, 3f, 7f)
                arcToRelative(5f, 5f, 0f, false, true, 5f, -5f)
                close()
                moveTo(6.35f, 6.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(2f, -2f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(8.5f, 5.71f)
                verticalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(5.7f)
                lineTo(6.35f, 6.86f)
                close()
            }
        }.build()
        return _LocationArrowUp16!!
    }

@Suppress("ObjectPropertyName")
private var _LocationArrowUp16: ImageVector? = null

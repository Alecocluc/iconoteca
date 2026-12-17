package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DatabaseArrowUp16: ImageVector
    get() {
        if (_DatabaseArrowUp16 != null) {
            return _DatabaseArrowUp16!!
        }
        _DatabaseArrowUp16 = ImageVector.Builder(
            name = "DatabaseArrowUp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.24f, 14.97f)
                curveTo(4.78f, 14.8f, 3f, 13.8f, 3f, 12.5f)
                verticalLineTo(5.49f)
                curveTo(4.06f, 6.4f, 5.86f, 7f, 8f, 7f)
                horizontalLineToRelative(0.35f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1.11f, 7.97f)
                close()
                moveTo(8f, 6f)
                curveToRelative(2.76f, 0f, 5f, -1.12f, 5f, -2.5f)
                reflectiveCurveTo(10.76f, 1f, 8f, 1f)
                reflectiveCurveTo(3f, 2.12f, 3f, 3.5f)
                reflectiveCurveTo(5.24f, 6f, 8f, 6f)
                close()
                moveToRelative(8f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.15f, -0.35f)
                lineToRelative(-2f, -2f)
                arcTo(0.5f, 0.5f, 0f, false, false, 11.5f, 9f)
                arcToRelative(0.49f, 0.49f, 0f, false, false, -0.35f, 0.14f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.71f)
                lineTo(11f, 10.71f)
                verticalLineToRelative(2.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-2.8f)
                lineToRelative(1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                close()
            }
        }.build()
        return _DatabaseArrowUp16!!
    }

@Suppress("ObjectPropertyName")
private var _DatabaseArrowUp16: ImageVector? = null

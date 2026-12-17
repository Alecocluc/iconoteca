package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DatabaseArrowUp16: ImageVector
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
                moveTo(4f, 12.5f)
                verticalLineTo(5.02f)
                arcTo(7.4f, 7.4f, 0f, false, false, 8f, 6f)
                arcToRelative(7.4f, 7.4f, 0f, false, false, 4f, -0.98f)
                verticalLineToRelative(1f)
                curveToRelative(0.34f, 0.03f, 0.68f, 0.1f, 1f, 0.19f)
                verticalLineTo(3.5f)
                curveTo(13f, 2.08f, 10.85f, 1f, 8f, 1f)
                reflectiveCurveTo(3f, 2.08f, 3f, 3.5f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 1.3f, 1.78f, 2.3f, 4.24f, 2.47f)
                curveToRelative(-0.27f, -0.33f, -0.5f, -0.7f, -0.7f, -1.08f)
                curveTo(4.96f, 13.63f, 4f, 12.98f, 4f, 12.5f)
                close()
                moveTo(8f, 2f)
                curveToRelative(2.44f, 0f, 4f, 0.89f, 4f, 1.5f)
                reflectiveCurveTo(10.44f, 5f, 8f, 5f)
                reflectiveCurveToRelative(-4f, -0.89f, -4f, -1.5f)
                reflectiveCurveTo(5.56f, 2f, 8f, 2f)
                close()
                moveToRelative(3.5f, 5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -9f)
                close()
                moveToRelative(2.35f, 4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineTo(12f, 10.71f)
                verticalLineToRelative(2.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2.8f)
                lineToRelative(-1.14f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, -0.7f)
                lineToRelative(2f, -2f)
                arcTo(0.5f, 0.5f, 0f, false, true, 11.5f, 9f)
                arcToRelative(0.49f, 0.49f, 0f, false, true, 0.36f, 0.15f)
                lineToRelative(2f, 2f)
                curveToRelative(0.19f, 0.2f, 0.19f, 0.5f, 0f, 0.7f)
                close()
            }
        }.build()
        return _DatabaseArrowUp16!!
    }

@Suppress("ObjectPropertyName")
private var _DatabaseArrowUp16: ImageVector? = null

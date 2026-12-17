package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DatabaseArrowDown20: ImageVector
    get() {
        if (_DatabaseArrowDown20 != null) {
            return _DatabaseArrowDown20!!
        }
        _DatabaseArrowDown20 = ImageVector.Builder(
            name = "DatabaseArrowDown20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 8f)
                curveToRelative(3.31f, 0f, 6f, -1.34f, 6f, -3f)
                reflectiveCurveToRelative(-2.69f, -3f, -6f, -3f)
                reflectiveCurveToRelative(-6f, 1.34f, -6f, 3f)
                reflectiveCurveToRelative(2.69f, 3f, 6f, 3f)
                close()
                moveToRelative(4.69f, 0.02f)
                curveToRelative(0.47f, -0.24f, 0.93f, -0.54f, 1.31f, -0.9f)
                verticalLineToRelative(2.09f)
                arcTo(5.5f, 5.5f, 0f, false, false, 10.26f, 18f)
                horizontalLineTo(10f)
                curveToRelative(-3.31f, 0f, -6f, -1.34f, -6f, -3f)
                verticalLineTo(7.12f)
                curveToRelative(0.38f, 0.36f, 0.84f, 0.66f, 1.31f, 0.9f)
                curveTo(6.56f, 8.64f, 8.22f, 9f, 10f, 9f)
                curveToRelative(1.78f, 0f, 3.44f, -0.36f, 4.69f, -0.98f)
                close()
                moveTo(19f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4.85f, 2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.15f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(15f, 15.29f)
                verticalLineTo(12.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2.8f)
                lineToRelative(-1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                close()
            }
        }.build()
        return _DatabaseArrowDown20!!
    }

@Suppress("ObjectPropertyName")
private var _DatabaseArrowDown20: ImageVector? = null

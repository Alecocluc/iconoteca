package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataUsageEdit24: ImageVector
    get() {
        if (_DataUsageEdit24 != null) {
            return _DataUsageEdit24!!
        }
        _DataUsageEdit24 = ImageVector.Builder(
            name = "DataUsageEdit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 4.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 17.25f, 2f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 4.75f)
                verticalLineToRelative(12.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 20f)
                horizontalLineToRelative(6.67f)
                lineToRelative(0.1f, -0.42f)
                curveToRelative(0.16f, -0.65f, 0.5f, -1.24f, 0.97f, -1.72f)
                lineToRelative(2.16f, -2.15f)
                arcToRelative(0.71f, 0.71f, 0f, false, true, -0.15f, -0.44f)
                verticalLineTo(6.73f)
                curveToRelative(0f, -0.4f, 0.34f, -0.73f, 0.75f, -0.73f)
                reflectiveCurveToRelative(0.75f, 0.33f, 0.75f, 0.73f)
                verticalLineToRelative(7.62f)
                lineToRelative(2.4f, -2.39f)
                arcToRelative(3.27f, 3.27f, 0f, false, true, 1.6f, -0.88f)
                verticalLineTo(4.75f)
                close()
                moveToRelative(-14f, 4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-6.5f)
                close()
                moveToRelative(4.25f, 2.98f)
                curveToRelative(0f, -0.4f, 0.32f, -0.73f, 0.73f, -0.73f)
                curveToRelative(0.4f, 0f, 0.73f, 0.31f, 0.73f, 0.72f)
                lineToRelative(0.04f, 3.54f)
                curveToRelative(0f, 0.4f, -0.32f, 0.73f, -0.73f, 0.74f)
                arcToRelative(0.73f, 0.73f, 0f, false, true, -0.73f, -0.72f)
                lineToRelative(-0.04f, -3.55f)
                close()
                moveToRelative(8.85f, 0.94f)
                lineToRelative(-5.9f, 5.9f)
                curveToRelative(-0.35f, 0.35f, -0.6f, 0.78f, -0.7f, 1.25f)
                lineToRelative(-0.47f, 1.83f)
                curveToRelative(-0.2f, 0.8f, 0.53f, 1.52f, 1.32f, 1.32f)
                lineToRelative(1.83f, -0.46f)
                curveToRelative(0.47f, -0.12f, 0.9f, -0.36f, 1.25f, -0.7f)
                lineToRelative(5.9f, -5.9f)
                arcToRelative(2.29f, 2.29f, 0f, false, false, -3.23f, -3.24f)
                close()
            }
        }.build()
        return _DataUsageEdit24!!
    }

@Suppress("ObjectPropertyName")
private var _DataUsageEdit24: ImageVector? = null

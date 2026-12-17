package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataUsageCheckmark20: ImageVector
    get() {
        if (_DataUsageCheckmark20 != null) {
            return _DataUsageCheckmark20!!
        }
        _DataUsageCheckmark20 = ImageVector.Builder(
            name = "DataUsageCheckmark20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.72f, 0.45f)
                curveToRelative(0.08f, -0.26f, 0.17f, -0.5f, 0.28f, -0.74f)
                verticalLineTo(9.5f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9f, 9f)
                close()
                moveToRelative(-5f, 6f)
                horizontalLineToRelative(5.02f)
                curveToRelative(0.03f, 0.34f, 0.1f, 0.68f, 0.19f, 1f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(5.2f)
                curveToRelative(-0.32f, -0.08f, -0.66f, -0.15f, -1f, -0.18f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                close()
                moveToRelative(9f, -9.5f)
                verticalLineToRelative(3.7f)
                curveToRelative(-0.35f, 0.1f, -0.68f, 0.24f, -1f, 0.4f)
                verticalLineTo(5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveToRelative(-8f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(14f, 7f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-2.85f, -1.85f)
                lineToRelative(-2.65f, 2.64f)
                lineToRelative(-0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                close()
            }
        }.build()
        return _DataUsageCheckmark20!!
    }

@Suppress("ObjectPropertyName")
private var _DataUsageCheckmark20: ImageVector? = null

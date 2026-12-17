package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataUsageCheckmark28: ImageVector
    get() {
        if (_DataUsageCheckmark28 != null) {
            return _DataUsageCheckmark28!!
        }
        _DataUsageCheckmark28 = ImageVector.Builder(
            name = "DataUsageCheckmark28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 2f)
                arcTo(3.75f, 3.75f, 0f, false, false, 2f, 5.75f)
                verticalLineToRelative(14.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5.75f, 24f)
                horizontalLineToRelative(8.12f)
                arcToRelative(7.47f, 7.47f, 0f, false, true, -0.72f, -5.02f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.9f, -0.73f)
                verticalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(3.48f)
                arcToRelative(7.53f, 7.53f, 0f, false, true, 3.75f, -3.6f)
                verticalLineTo(7.74f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(5.4f)
                arcToRelative(7.53f, 7.53f, 0f, false, true, 5f, 0.71f)
                verticalLineTo(5.76f)
                arcTo(3.75f, 3.75f, 0f, false, false, 20.25f, 2f)
                horizontalLineTo(5.75f)
                close()
                moveToRelative(2.75f, 8.75f)
                verticalLineToRelative(7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-7.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(27f, 20.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, true, -13f, 0f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                close()
                moveToRelative(-2.65f, -2.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(19f, 22.29f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(5f, -5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _DataUsageCheckmark28!!
    }

@Suppress("ObjectPropertyName")
private var _DataUsageCheckmark28: ImageVector? = null

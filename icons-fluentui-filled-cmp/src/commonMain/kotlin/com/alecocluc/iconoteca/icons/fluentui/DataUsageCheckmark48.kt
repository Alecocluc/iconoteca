package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataUsageCheckmark48: ImageVector
    get() {
        if (_DataUsageCheckmark48 != null) {
            return _DataUsageCheckmark48!!
        }
        _DataUsageCheckmark48 = ImageVector.Builder(
            name = "DataUsageCheckmark48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 10f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(24f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                verticalLineToRelative(13f)
                arcToRelative(12.96f, 12.96f, 0f, false, false, -8f, -0.65f)
                verticalLineToRelative(-9.1f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(9.97f)
                arcToRelative(13.05f, 13.05f, 0f, false, false, -6.25f, 6.21f)
                verticalLineToRelative(-6.18f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(7.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.61f, 1.2f)
                arcTo(13.04f, 13.04f, 0f, false, false, 23f, 40f)
                horizontalLineTo(10f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(10f)
                close()
                moveToRelative(10.5f, 8.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, -2.5f, 0f)
                verticalLineToRelative(12.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineToRelative(-12.5f)
                close()
                moveTo(46f, 35f)
                arcToRelative(11f, 11f, 0f, true, true, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, true, 22f, 0f)
                close()
                moveToRelative(-4.3f, -4.7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 0f)
                lineTo(33f, 37.58f)
                lineToRelative(-3.3f, -3.3f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.42f)
                lineToRelative(4f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(8f, -8f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, -1.42f)
                close()
            }
        }.build()
        return _DataUsageCheckmark48!!
    }

@Suppress("ObjectPropertyName")
private var _DataUsageCheckmark48: ImageVector? = null

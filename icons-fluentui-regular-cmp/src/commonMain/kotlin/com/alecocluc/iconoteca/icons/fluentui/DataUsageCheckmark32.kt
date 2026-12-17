package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataUsageCheckmark32: ImageVector
    get() {
        if (_DataUsageCheckmark32 != null) {
            return _DataUsageCheckmark32!!
        }
        _DataUsageCheckmark32 = ImageVector.Builder(
            name = "DataUsageCheckmark32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 2f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 6.5f)
                verticalLineToRelative(17f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 28f)
                horizontalLineToRelative(9.2f)
                arcToRelative(8.95f, 8.95f, 0f, false, true, -0.85f, -2f)
                horizontalLineTo(6.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 23.5f)
                verticalLineToRelative(-17f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 4f)
                horizontalLineToRelative(17f)
                arcTo(2.5f, 2.5f, 0f, false, true, 26f, 6.5f)
                verticalLineToRelative(8.35f)
                curveToRelative(0.7f, 0.2f, 1.38f, 0.5f, 2f, 0.85f)
                verticalLineTo(6.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 23.5f, 2f)
                horizontalLineToRelative(-17f)
                close()
                moveToRelative(8.14f, 19.93f)
                curveToRelative(0.21f, -1.24f, 0.69f, -2.4f, 1.36f, -3.4f)
                verticalLineTo(16f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 0.64f, 0.93f)
                close()
                moveTo(20f, 15.21f)
                curveToRelative(0.63f, -0.27f, 1.3f, -0.47f, 2f, -0.59f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(6.2f)
                close()
                moveTo(10f, 12f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-9f)
                close()
                moveToRelative(13.5f, 4f)
                arcToRelative(7.5f, 7.5f, 0f, true, true, 0f, 15f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 0f, -15f)
                close()
                moveToRelative(4.53f, 4.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 0f)
                lineToRelative(-4.72f, 4.72f)
                lineToRelative(-1.97f, -1.97f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.3f, 0.3f, 0.77f, 0.3f, 1.06f, 0f)
                lineToRelative(5.25f, -5.25f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                close()
            }
        }.build()
        return _DataUsageCheckmark32!!
    }

@Suppress("ObjectPropertyName")
private var _DataUsageCheckmark32: ImageVector? = null

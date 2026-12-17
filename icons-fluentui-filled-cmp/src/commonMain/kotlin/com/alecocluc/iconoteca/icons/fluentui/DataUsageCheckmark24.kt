package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataUsageCheckmark24: ImageVector
    get() {
        if (_DataUsageCheckmark24 != null) {
            return _DataUsageCheckmark24!!
        }
        _DataUsageCheckmark24 = ImageVector.Builder(
            name = "DataUsageCheckmark24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.25f, 2f)
                arcTo(2.75f, 2.75f, 0f, false, true, 20f, 4.75f)
                verticalLineToRelative(6.75f)
                arcToRelative(6.48f, 6.48f, 0f, false, false, -4f, -0.33f)
                verticalLineTo(6.73f)
                curveToRelative(0f, -0.4f, -0.34f, -0.73f, -0.75f, -0.73f)
                arcToRelative(0.74f, 0.74f, 0f, false, false, -0.75f, 0.73f)
                verticalLineToRelative(5f)
                arcToRelative(6.53f, 6.53f, 0f, false, false, -2.76f, 2.75f)
                lineToRelative(-0.03f, -2.76f)
                arcToRelative(0.73f, 0.73f, 0f, false, false, -1.46f, 0.01f)
                lineToRelative(0.04f, 3.55f)
                arcToRelative(0.73f, 0.73f, 0f, false, false, 0.89f, 0.7f)
                arcTo(6.51f, 6.51f, 0f, false, false, 11.5f, 20f)
                horizontalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 2f, 17.25f)
                verticalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4.75f, 2f)
                horizontalLineToRelative(12.5f)
                close()
                moveTo(6.75f, 8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-6.5f)
                arcTo(0.75f, 0.75f, 0f, false, false, 6.75f, 8f)
                close()
                moveTo(23f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-2.15f, -2.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-3.65f, 3.64f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(4f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
            }
        }.build()
        return _DataUsageCheckmark24!!
    }

@Suppress("ObjectPropertyName")
private var _DataUsageCheckmark24: ImageVector? = null

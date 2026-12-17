package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClockArrowDownload20: ImageVector
    get() {
        if (_ClockArrowDownload20 != null) {
            return _ClockArrowDownload20!!
        }
        _ClockArrowDownload20 = ImageVector.Builder(
            name = "ClockArrowDownload20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 1f)
                arcToRelative(8f, 8f, 0f, true, true, -0.59f, 15.98f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -7.39f, -7.39f)
                lineTo(3f, 9f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                close()
                moveToRelative(-0.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineToRelative(5.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, 0.41f)
                horizontalLineToRelative(3.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.09f, -1f)
                horizontalLineTo(11f)
                verticalLineTo(4.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.41f)
                close()
                moveTo(1f, 14.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4f, -4.47f)
                verticalLineToRelative(3.76f)
                lineToRelative(-0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineToRelative(-0.65f, 0.64f)
                verticalLineToRelative(-3.76f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -5f, 4.47f)
                close()
                moveToRelative(7f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _ClockArrowDownload20!!
    }

@Suppress("ObjectPropertyName")
private var _ClockArrowDownload20: ImageVector? = null

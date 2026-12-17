package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClockArrowDownload24: ImageVector
    get() {
        if (_ClockArrowDownload24 != null) {
            return _ClockArrowDownload24!!
        }
        _ClockArrowDownload24 = ImageVector.Builder(
            name = "ClockArrowDownload24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.25f, 12.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(11f)
                horizontalLineToRelative(3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
                moveTo(13f, 1f)
                arcToRelative(10f, 10f, 0f, false, false, -9.95f, 11f)
                arcTo(6.5f, 6.5f, 0f, false, true, 12f, 20.95f)
                arcTo(10f, 10f, 0f, true, false, 13f, 1f)
                close()
                moveTo(1f, 17.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 5f, -5.48f)
                verticalLineToRelative(5.77f)
                lineToRelative(-1.65f, -1.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(7f, 17.79f)
                verticalLineToRelative(-5.77f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -6f, 5.48f)
                close()
                moveToRelative(2.5f, 3f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
            }
        }.build()
        return _ClockArrowDownload24!!
    }

@Suppress("ObjectPropertyName")
private var _ClockArrowDownload24: ImageVector? = null

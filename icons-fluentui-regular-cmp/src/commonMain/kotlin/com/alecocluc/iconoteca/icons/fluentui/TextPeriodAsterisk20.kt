package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextPeriodAsterisk20: ImageVector
    get() {
        if (_TextPeriodAsterisk20 != null) {
            return _TextPeriodAsterisk20!!
        }
        _TextPeriodAsterisk20 = ImageVector.Builder(
            name = "TextPeriodAsterisk20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2.46f)
                lineTo(8.65f, 6.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.3f, 0.95f)
                lineToRelative(2.34f, 0.76f)
                lineToRelative(-1.45f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.8f, 0.59f)
                lineToRelative(1.46f, -2f)
                lineToRelative(1.45f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.8f, -0.59f)
                lineToRelative(-1.44f, -2f)
                lineToRelative(2.34f, -0.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.3f, -0.95f)
                lineTo(12f, 6.96f)
                verticalLineTo(4.5f)
                close()
                moveTo(6f, 16f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _TextPeriodAsterisk20!!
    }

@Suppress("ObjectPropertyName")
private var _TextPeriodAsterisk20: ImageVector? = null

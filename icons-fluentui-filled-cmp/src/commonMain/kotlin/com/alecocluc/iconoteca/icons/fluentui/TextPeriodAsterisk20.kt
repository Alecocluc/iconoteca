package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextPeriodAsterisk20: ImageVector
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
                moveTo(12.25f, 4.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineToRelative(1.86f)
                lineToRelative(-1.77f, -0.58f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.46f, 1.43f)
                lineToRelative(1.77f, 0.58f)
                lineToRelative(-1.1f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.22f, 0.88f)
                lineToRelative(1.09f, -1.5f)
                lineToRelative(1.09f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.21f, -0.88f)
                lineToRelative(-1.09f, -1.5f)
                lineToRelative(1.77f, -0.58f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.46f, -1.43f)
                lineToRelative(-1.77f, 0.58f)
                verticalLineTo(4.75f)
                close()
                moveTo(6.5f, 16f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
            }
        }.build()
        return _TextPeriodAsterisk20!!
    }

@Suppress("ObjectPropertyName")
private var _TextPeriodAsterisk20: ImageVector? = null

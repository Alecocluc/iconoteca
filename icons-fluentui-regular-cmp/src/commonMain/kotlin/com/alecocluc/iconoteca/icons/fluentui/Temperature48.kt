package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Temperature48: ImageVector
    get() {
        if (_Temperature48 != null) {
            return _Temperature48!!
        }
        _Temperature48 = ImageVector.Builder(
            name = "Temperature48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 8.5f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.5f, 3.5f)
                verticalLineToRelative(15.79f)
                lineToRelative(-0.46f, 0.37f)
                arcTo(6.24f, 6.24f, 0f, false, false, 24f, 39.25f)
                arcToRelative(6.25f, 6.25f, 0f, false, false, 3.96f, -11.09f)
                lineToRelative(-0.46f, -0.37f)
                verticalLineTo(12f)
                arcTo(3.5f, 3.5f, 0f, false, false, 24f, 8.5f)
                close()
                moveTo(18f, 12f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(14.63f)
                arcToRelative(8.75f, 8.75f, 0f, true, true, -12f, 0f)
                verticalLineTo(12f)
                close()
                moveToRelative(10f, 21f)
                arcToRelative(4f, 4f, 0f, true, true, -5.25f, -3.8f)
                verticalLineTo(18.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 2.5f, 0f)
                verticalLineTo(29.2f)
                arcTo(4f, 4f, 0f, false, true, 28f, 33f)
                close()
            }
        }.build()
        return _Temperature48!!
    }

@Suppress("ObjectPropertyName")
private var _Temperature48: ImageVector? = null

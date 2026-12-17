package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Channel24: ImageVector
    get() {
        if (_Channel24 != null) {
            return _Channel24!!
        }
        _Channel24 = ImageVector.Builder(
            name = "Channel24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.75f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, true, 21f, 6.07f)
                verticalLineToRelative(11.68f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.07f, 3.24f)
                lineToRelative(-0.18f, 0.01f)
                horizontalLineTo(6.25f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -3.24f, -3.07f)
                lineTo(3f, 17.75f)
                verticalLineTo(9.37f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(8.38f)
                curveToRelative(0f, 0.92f, 0.7f, 1.67f, 1.6f, 1.74f)
                lineToRelative(0.15f, 0.01f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.92f, 0f, 1.67f, -0.7f, 1.74f, -1.6f)
                lineToRelative(0.01f, -0.15f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.92f, -0.7f, -1.67f, -1.6f, -1.74f)
                lineToRelative(-0.15f, -0.01f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.6f, 0f, -1.13f, 0.3f, -1.44f, 0.76f)
                arcToRelative(2.23f, 2.23f, 0f, false, false, -1.59f, -0.2f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 2.85f, -2.05f)
                lineTo(6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
                moveToRelative(-4.5f, 10f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.49f)
                horizontalLineToRelative(4.6f)
                close()
                moveToRelative(2f, -3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.49f)
                horizontalLineToRelative(-6.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.49f)
                horizontalLineToRelative(6.6f)
                close()
                moveTo(3.75f, 6f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
            }
        }.build()
        return _Channel24!!
    }

@Suppress("ObjectPropertyName")
private var _Channel24: ImageVector? = null

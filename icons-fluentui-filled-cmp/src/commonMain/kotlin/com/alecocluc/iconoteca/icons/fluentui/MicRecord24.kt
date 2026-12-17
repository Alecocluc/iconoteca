package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MicRecord24: ImageVector
    get() {
        if (_MicRecord24 != null) {
            return _MicRecord24!!
        }
        _MicRecord24 = ImageVector.Builder(
            name = "MicRecord24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 17.5f)
                curveToRelative(0f, 1.1f, 0.27f, 2.13f, 0.75f, 3.03f)
                verticalLineToRelative(0.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineToRelative(-2.37f)
                arcTo(6.75f, 6.75f, 0f, false, true, 4f, 12.48f)
                verticalLineToRelative(-0.73f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, -0.1f)
                verticalLineToRelative(0.6f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, 5.03f, 5.25f)
                horizontalLineTo(11f)
                close()
                moveToRelative(0.17f, -1.5f)
                arcTo(6.51f, 6.51f, 0f, false, true, 15f, 11.5f)
                verticalLineTo(6f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(6f)
                arcToRelative(4f, 4f, 0f, false, false, 4.17f, 4f)
                close()
                moveTo(20f, 17.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(3f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-9.5f, 0f)
                arcToRelative(4f, 4f, 0f, true, false, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                close()
            }
        }.build()
        return _MicRecord24!!
    }

@Suppress("ObjectPropertyName")
private var _MicRecord24: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookPulse20: ImageVector
    get() {
        if (_BookPulse20 != null) {
            return _BookPulse20!!
        }
        _BookPulse20 = ImageVector.Builder(
            name = "BookPulse20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 16f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(11f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                close()
                moveTo(15f, 4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(10f)
                verticalLineTo(4f)
                close()
                moveTo(9.46f, 6.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.9f, -0.02f)
                lineTo(7.18f, 9f)
                horizontalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.45f, -0.28f)
                lineToRelative(1.03f, -2.06f)
                lineToRelative(2.06f, 4.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.89f, 0.05f)
                lineTo(13.28f, 10f)
                horizontalLineToRelative(0.22f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.43f, 0.24f)
                lineToRelative(-1f, 1.69f)
                lineToRelative(-2.11f, -4.64f)
                close()
            }
        }.build()
        return _BookPulse20!!
    }

@Suppress("ObjectPropertyName")
private var _BookPulse20: ImageVector? = null

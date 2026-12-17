package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Flash12: ImageVector
    get() {
        if (_Flash12 != null) {
            return _Flash12!!
        }
        _Flash12 = ImageVector.Builder(
            name = "Flash12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.47f, 0.66f)
                lineTo(7.7f, 4f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.38f, 0.82f)
                lineToRelative(-4.8f, 5.75f)
                arcToRelative(1.18f, 1.18f, 0f, false, true, -2.03f, -1.1f)
                lineTo(3.82f, 7f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.48f, -0.64f)
                lineToRelative(1.5f, -5f)
                lineToRelative(0.03f, -0.08f)
                arcTo(0.5f, 0.5f, 0f, false, true, 4f, 1f)
                horizontalLineToRelative(4f)
                close()
                moveTo(3.17f, 6f)
                horizontalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.48f, 0.65f)
                lineTo(4f, 9.76f)
                arcToRelative(0.18f, 0.18f, 0f, false, false, 0.31f, 0.17f)
                lineTo(8.43f, 5f)
                horizontalLineTo(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.47f, -0.66f)
                lineTo(7.3f, 2f)
                horizontalLineTo(4.37f)
                lineToRelative(-1.2f, 4f)
                close()
            }
        }.build()
        return _Flash12!!
    }

@Suppress("ObjectPropertyName")
private var _Flash12: ImageVector? = null

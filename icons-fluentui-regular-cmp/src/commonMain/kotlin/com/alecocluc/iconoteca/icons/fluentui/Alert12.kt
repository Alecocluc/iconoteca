package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Alert12: ImageVector
    get() {
        if (_Alert12 != null) {
            return _Alert12!!
        }
        _Alert12 = ImageVector.Builder(
            name = "Alert12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.05f, 0.22f)
                lineTo(2.3f, 8f)
                horizontalLineToRelative(7.38f)
                lineToRelative(-0.64f, -1.28f)
                arcTo(0.5f, 0.5f, 0f, false, true, 9f, 6.5f)
                verticalLineTo(5f)
                arcToRelative(3f, 3f, 0f, false, false, -6f, 0f)
                close()
                moveToRelative(1f, 4f)
                horizontalLineTo(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.45f, -0.72f)
                lineTo(2f, 6.38f)
                verticalLineTo(5f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                verticalLineToRelative(1.38f)
                lineToRelative(0.95f, 1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.45f, 0.72f)
                horizontalLineTo(8f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                close()
                moveToRelative(3f, 0f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
            }
        }.build()
        return _Alert12!!
    }

@Suppress("ObjectPropertyName")
private var _Alert12: ImageVector? = null

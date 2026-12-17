package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowFit24: ImageVector
    get() {
        if (_ArrowFit24 != null) {
            return _ArrowFit24!!
        }
        _ArrowFit24 = ImageVector.Builder(
            name = "ArrowFit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.18f, 7.52f)
                arcToRelative(1f, 1f, 0f, false, true, 0.05f, 1.41f)
                lineTo(5.3f, 11f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(5.3f)
                lineToRelative(1.93f, 2.07f)
                arcToRelative(1f, 1f, 0f, false, true, -1.46f, 1.36f)
                lineToRelative(-3.5f, -3.75f)
                arcTo(0.99f, 0.99f, 0f, false, true, 2f, 12f)
                arcToRelative(1f, 1f, 0f, false, true, 0.27f, -0.68f)
                lineToRelative(3.5f, -3.75f)
                arcToRelative(1f, 1f, 0f, false, true, 1.41f, -0.05f)
                close()
                moveToRelative(9.64f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -0.05f, 1.41f)
                lineTo(18.7f, 11f)
                horizontalLineTo(14f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(4.7f)
                lineToRelative(-1.93f, 2.07f)
                arcToRelative(1f, 1f, 0f, false, false, 1.46f, 1.36f)
                lineToRelative(3.5f, -3.75f)
                arcToRelative(1.04f, 1.04f, 0f, false, false, 0.15f, -0.2f)
                arcToRelative(1f, 1f, 0f, false, false, -0.15f, -1.16f)
                lineToRelative(-3.5f, -3.75f)
                arcToRelative(1f, 1f, 0f, false, false, -1.41f, -0.05f)
                close()
            }
        }.build()
        return _ArrowFit24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFit24: ImageVector? = null

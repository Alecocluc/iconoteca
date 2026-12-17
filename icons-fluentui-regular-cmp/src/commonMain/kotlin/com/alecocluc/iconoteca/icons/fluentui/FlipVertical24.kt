package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlipVertical24: ImageVector
    get() {
        if (_FlipVertical24 != null) {
            return _FlipVertical24!!
        }
        _FlipVertical24 = ImageVector.Builder(
            name = "FlipVertical24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.66f, 2.12f)
                curveToRelative(0.21f, 0.14f, 0.34f, 0.38f, 0.34f, 0.63f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.31f, -1.43f)
                lineToRelative(16.5f, -7.5f)
                curveToRelative(0.23f, -0.1f, 0.5f, -0.09f, 0.72f, 0.05f)
                close()
                moveTo(6.2f, 9.5f)
                horizontalLineTo(18.5f)
                verticalLineTo(3.91f)
                lineTo(6.21f, 9.5f)
                close()
                moveTo(20f, 21.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.71f, 0.45f)
                lineToRelative(-17f, -8f)
                arcTo(0.5f, 0.5f, 0f, false, true, 2.5f, 13f)
                horizontalLineToRelative(17f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(8f)
                close()
            }
        }.build()
        return _FlipVertical24!!
    }

@Suppress("ObjectPropertyName")
private var _FlipVertical24: ImageVector? = null

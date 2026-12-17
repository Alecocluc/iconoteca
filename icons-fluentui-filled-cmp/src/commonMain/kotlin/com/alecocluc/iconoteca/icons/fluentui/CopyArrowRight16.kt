package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CopyArrowRight16: ImageVector
    get() {
        if (_CopyArrowRight16 != null) {
            return _CopyArrowRight16!!
        }
        _CopyArrowRight16 = ImageVector.Builder(
            name = "CopyArrowRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 7f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveTo(5f, 9f)
                curveToRelative(0f, 0.89f, 0.39f, 1.69f, 1f, 2.24f)
                arcTo(5.6f, 5.6f, 0f, false, false, 6.6f, 14f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(7f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(4f)
                close()
                moveToRelative(6.85f, 0.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(12.29f, 11f)
                horizontalLineTo(9.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.8f)
                lineToRelative(-1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.15f, -0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, -0.35f)
                lineToRelative(-2f, -2f)
                close()
                moveTo(12f, 2f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(2.6f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -7.77f, 3.33f)
                curveTo(6.08f, 9.65f, 6f, 9.33f, 6f, 9f)
                verticalLineTo(4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(4f)
                close()
            }
        }.build()
        return _CopyArrowRight16!!
    }

@Suppress("ObjectPropertyName")
private var _CopyArrowRight16: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CopyArrowRight20: ImageVector
    get() {
        if (_CopyArrowRight20 != null) {
            return _CopyArrowRight20!!
        }
        _CopyArrowRight20 = ImageVector.Builder(
            name = "CopyArrowRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 10f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveTo(7f, 7f)
                horizontalLineTo(5.5f)
                curveTo(4.67f, 7f, 4f, 7.67f, 4f, 8.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3.7f)
                curveToRelative(0.1f, 0.35f, 0.24f, 0.68f, 0.4f, 1f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 6f)
                horizontalLineTo(7f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(7.85f, 5.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(15.29f, 14f)
                horizontalLineTo(12.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2.8f)
                lineToRelative(-1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.15f, -0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, -0.35f)
                lineToRelative(-2f, -2f)
                close()
                moveTo(14.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineToRelative(4.1f)
                curveToRelative(-0.32f, -0.16f, -0.65f, -0.3f, -1f, -0.4f)
                verticalLineTo(5.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-4f)
                curveTo(9.67f, 4f, 9f, 4.67f, 9f, 5.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.38f, 0.14f, 0.73f, 0.38f, 1f)
                curveToRelative(-0.13f, 0.33f, -0.24f, 0.69f, -0.3f, 1.06f)
                arcTo(2.5f, 2.5f, 0f, false, true, 8f, 11.5f)
                verticalLineToRelative(-6f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10.5f, 3f)
                horizontalLineToRelative(4f)
                close()
            }
        }.build()
        return _CopyArrowRight20!!
    }

@Suppress("ObjectPropertyName")
private var _CopyArrowRight20: ImageVector? = null

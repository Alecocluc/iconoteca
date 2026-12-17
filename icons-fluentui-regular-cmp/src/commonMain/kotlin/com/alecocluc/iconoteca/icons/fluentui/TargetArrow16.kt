package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TargetArrow16: ImageVector
    get() {
        if (_TargetArrow16 != null) {
            return _TargetArrow16!!
        }
        _TargetArrow16 = ImageVector.Builder(
            name = "TargetArrow16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.7f, 1.04f)
                curveToRelative(0.18f, 0.08f, 0.3f, 0.26f, 0.3f, 0.46f)
                verticalLineTo(4f)
                horizontalLineToRelative(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, 0.85f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.35f, 0.15f)
                horizontalLineTo(9.7f)
                lineToRelative(-0.73f, 0.74f)
                arcTo(1f, 1f, 0f, true, true, 7f, 8f)
                verticalLineToRelative(-0.05f)
                arcToRelative(1f, 1f, 0f, false, true, 1.26f, -0.92f)
                lineTo(9f, 6.3f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, -0.35f)
                lineToRelative(2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.54f, -0.11f)
                close()
                moveTo(12.3f, 6f)
                lineToRelative(1f, -1f)
                horizontalLineToRelative(-1.8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(2.7f)
                lineToRelative(-1f, 1f)
                verticalLineTo(6f)
                horizontalLineToRelative(2.3f)
                close()
                moveToRelative(1.65f, 1.18f)
                arcToRelative(6f, 6f, 0f, true, true, -5.12f, -5.12f)
                lineToRelative(-0.39f, 0.38f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.35f, 0.56f)
                horizontalLineTo(8f)
                arcToRelative(5f, 5f, 0f, true, false, 5f, 4.91f)
                curveToRelative(0.2f, -0.07f, 0.4f, -0.19f, 0.56f, -0.35f)
                lineToRelative(0.39f, -0.38f)
                close()
                moveTo(8f, 4.5f)
                arcTo(3.5f, 3.5f, 0f, true, false, 11.5f, 8f)
                horizontalLineToRelative(-1f)
                arcTo(2.5f, 2.5f, 0f, true, true, 8f, 5.5f)
                verticalLineToRelative(-1f)
                close()
            }
        }.build()
        return _TargetArrow16!!
    }

@Suppress("ObjectPropertyName")
private var _TargetArrow16: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TargetArrow16: ImageVector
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
                moveTo(12f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.85f, -0.35f)
                lineToRelative(-2f, 2f)
                arcTo(0.5f, 0.5f, 0f, false, false, 9f, 3.5f)
                verticalLineToRelative(2.8f)
                lineToRelative(-0.74f, 0.73f)
                arcTo(1f, 1f, 0f, false, false, 7f, 8f)
                arcToRelative(1f, 1f, 0f, true, false, 1.97f, -0.26f)
                lineTo(9.7f, 7f)
                horizontalLineToRelative(2.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.35f, -0.15f)
                lineToRelative(2f, -2f)
                arcTo(0.5f, 0.5f, 0f, false, false, 14.5f, 4f)
                horizontalLineTo(12f)
                verticalLineTo(1.5f)
                close()
                moveToRelative(1.94f, 5.68f)
                arcToRelative(6f, 6f, 0f, true, true, -5.12f, -5.12f)
                lineToRelative(-0.38f, 0.38f)
                arcTo(1.5f, 1.5f, 0f, false, false, 8f, 3.5f)
                arcTo(4.5f, 4.5f, 0f, true, false, 12.5f, 8f)
                curveToRelative(0.4f, 0f, 0.78f, -0.16f, 1.06f, -0.44f)
                lineToRelative(0.38f, -0.38f)
                close()
                moveTo(8f, 4.5f)
                arcTo(3.5f, 3.5f, 0f, true, false, 11.5f, 8f)
                horizontalLineToRelative(-1.38f)
                lineToRelative(-0.12f, 0.13f)
                arcTo(2f, 2f, 0f, true, true, 7.87f, 6f)
                lineTo(8f, 5.88f)
                verticalLineTo(4.5f)
                close()
            }
        }.build()
        return _TargetArrow16!!
    }

@Suppress("ObjectPropertyName")
private var _TargetArrow16: ImageVector? = null

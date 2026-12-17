package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CheckmarkCircleWarning16: ImageVector
    get() {
        if (_CheckmarkCircleWarning16 != null) {
            return _CheckmarkCircleWarning16!!
        }
        _CheckmarkCircleWarning16 = ImageVector.Builder(
            name = "CheckmarkCircleWarning16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 7f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, -0.34f)
                curveToRelative(0.1f, 0.13f, 0.2f, 0.28f, 0.3f, 0.45f)
                lineToRelative(0.58f, 1.18f)
                arcToRelative(7f, 7f, 0f, true, false, -7.6f, 5.68f)
                lineToRelative(0.5f, -0.97f)
                arcTo(6f, 6f, 0f, false, true, 1f, 7f)
                close()
                moveToRelative(8.85f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2.9f, 2.9f)
                lineToRelative(-1.4f, -1.4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineTo(5.9f, 9.1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3.25f, -3.25f)
                close()
                moveToRelative(0.75f, 1.7f)
                lineToRelative(-3.5f, 7f)
                arcTo(1f, 1f, 0f, false, false, 8f, 16f)
                horizontalLineToRelative(7f)
                arcToRelative(1f, 1f, 0f, false, false, 0.9f, -1.45f)
                lineToRelative(-3.5f, -7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.8f, 0f)
                close()
                moveTo(12f, 9.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                close()
                moveToRelative(-0.5f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                close()
            }
        }.build()
        return _CheckmarkCircleWarning16!!
    }

@Suppress("ObjectPropertyName")
private var _CheckmarkCircleWarning16: ImageVector? = null

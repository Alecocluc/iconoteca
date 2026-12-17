package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DecimalArrowLeft20: ImageVector
    get() {
        if (_DecimalArrowLeft20 != null) {
            return _DecimalArrowLeft20!!
        }
        _DecimalArrowLeft20 = ImageVector.Builder(
            name = "DecimalArrowLeft20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 6f, 5.5f)
                verticalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                verticalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 8.5f, 3f)
                close()
                moveTo(7f, 5.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                verticalLineToRelative(-4f)
                close()
                moveTo(3f, 12f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(12.5f, -9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 13f, 5.5f)
                verticalLineToRelative(3.7f)
                curveToRelative(0.32f, -0.08f, 0.66f, -0.15f, 1f, -0.18f)
                verticalLineTo(5.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                verticalLineToRelative(4.1f)
                curveToRelative(0.32f, 0.16f, 0.62f, 0.36f, 0.9f, 0.58f)
                curveToRelative(0.07f, -0.22f, 0.1f, -0.44f, 0.1f, -0.68f)
                verticalLineToRelative(-4f)
                arcTo(2.5f, 2.5f, 0f, false, false, 15.5f, 3f)
                close()
                moveToRelative(-1f, 16f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 9f)
                close()
                moveToRelative(-2.35f, -4.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.15f, 0.35f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.15f, 0.35f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(13.71f, 15f)
                horizontalLineToRelative(2.79f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2.8f)
                lineToRelative(1.15f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-2f, 2f)
                close()
            }
        }.build()
        return _DecimalArrowLeft20!!
    }

@Suppress("ObjectPropertyName")
private var _DecimalArrowLeft20: ImageVector? = null

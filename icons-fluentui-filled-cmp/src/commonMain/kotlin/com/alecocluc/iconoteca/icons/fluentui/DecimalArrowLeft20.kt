package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DecimalArrowLeft20: ImageVector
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
                moveToRelative(-1f, 2.5f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-4f)
                close()
                moveTo(3f, 12f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(12.5f, -9f)
                arcTo(2.5f, 2.5f, 0f, false, false, 13f, 5.5f)
                verticalLineToRelative(3.7f)
                curveToRelative(0.48f, -0.13f, 0.98f, -0.2f, 1.5f, -0.2f)
                verticalLineTo(5.5f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                verticalLineToRelative(3.87f)
                curveToRelative(0.51f, 0.2f, 0.98f, 0.48f, 1.4f, 0.81f)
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

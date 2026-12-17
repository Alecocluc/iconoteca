package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LayerDiagonal20: ImageVector
    get() {
        if (_LayerDiagonal20 != null) {
            return _LayerDiagonal20!!
        }
        _LayerDiagonal20 = ImageVector.Builder(
            name = "LayerDiagonal20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.68f, -0.46f)
                lineTo(3.95f, 5.36f)
                arcTo(1.5f, 1.5f, 0f, false, false, 3f, 6.76f)
                verticalLineToRelative(5.74f)
                curveToRelative(0f, 0.35f, 0.36f, 0.6f, 0.68f, 0.46f)
                lineToRelative(0.32f, -0.12f)
                verticalLineToRelative(1.07f)
                curveToRelative(-0.97f, 0.35f, -2f, -0.37f, -2f, -1.41f)
                verticalLineTo(6.75f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.58f, -2.32f)
                lineToRelative(5.87f, -2.32f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.05f, 1.3f)
                lineToRelative(-1f, 0.4f)
                verticalLineTo(3.5f)
                close()
                moveToRelative(3f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.68f, -0.46f)
                lineTo(6.63f, 7.49f)
                arcTo(1f, 1f, 0f, false, false, 6f, 8.4f)
                verticalLineToRelative(6.09f)
                curveToRelative(0f, 0.35f, 0.36f, 0.6f, 0.68f, 0.46f)
                lineTo(8f, 14.44f)
                verticalLineToRelative(1.08f)
                lineToRelative(-0.95f, 0.37f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 14.5f)
                verticalLineTo(8.42f)
                arcToRelative(2f, 2f, 0f, false, true, 1.26f, -1.85f)
                lineToRelative(6.19f, -2.45f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.05f, 1.4f)
                verticalLineToRelative(0.1f)
                lineToRelative(-1f, 0.39f)
                verticalLineToRelative(-0.5f)
                close()
                moveToRelative(2.82f, 1.54f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.68f, 0.46f)
                verticalLineToRelative(6.62f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.32f, 0.47f)
                lineToRelative(-6f, 2.37f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.68f, -0.46f)
                verticalLineTo(9.88f)
                curveToRelative(0f, -0.2f, 0.13f, -0.4f, 0.32f, -0.47f)
                lineToRelative(6f, -2.37f)
                close()
                moveTo(18f, 7.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.05f, -1.4f)
                lineToRelative(-6f, 2.38f)
                arcTo(1.5f, 1.5f, 0f, false, false, 9f, 9.88f)
                verticalLineToRelative(6.62f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.05f, 1.4f)
                lineToRelative(6f, -2.38f)
                curveToRelative(0.57f, -0.23f, 0.95f, -0.78f, 0.95f, -1.4f)
                verticalLineTo(7.5f)
                close()
            }
        }.build()
        return _LayerDiagonal20!!
    }

@Suppress("ObjectPropertyName")
private var _LayerDiagonal20: ImageVector? = null

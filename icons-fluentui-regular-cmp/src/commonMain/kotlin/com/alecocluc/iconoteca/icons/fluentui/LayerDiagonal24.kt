package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.LayerDiagonal24: ImageVector
    get() {
        if (_LayerDiagonal24 != null) {
            return _LayerDiagonal24!!
        }
        _LayerDiagonal24 = ImageVector.Builder(
            name = "LayerDiagonal24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1f, -0.7f)
                lineTo(4.64f, 6.02f)
                curveToRelative(-0.69f, 0.25f, -1.15f, 0.91f, -1.15f, 1.65f)
                verticalLineToRelative(6.08f)
                curveToRelative(0f, 0.52f, 0.52f, 0.88f, 1f, 0.7f)
                lineToRelative(0.5f, -0.17f)
                verticalLineToRelative(1.6f)
                curveToRelative(-1.46f, 0.5f, -3f, -0.58f, -3f, -2.13f)
                verticalLineTo(7.67f)
                curveToRelative(0f, -1.37f, 0.86f, -2.6f, 2.14f, -3.06f)
                lineToRelative(6.84f, -2.47f)
                arcTo(2.25f, 2.25f, 0f, false, true, 14f, 4.25f)
                verticalLineToRelative(0.18f)
                lineToRelative(-1.5f, 0.54f)
                verticalLineToRelative(-0.72f)
                close()
                moveToRelative(4f, 3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1f, -0.7f)
                lineToRelative(-7.18f, 2.6f)
                curveToRelative(-0.49f, 0.17f, -0.82f, 0.64f, -0.82f, 1.17f)
                verticalLineToRelative(6.43f)
                curveToRelative(0f, 0.52f, 0.52f, 0.88f, 1f, 0.7f)
                lineToRelative(0.5f, -0.17f)
                verticalLineToRelative(1.59f)
                curveToRelative(-1.46f, 0.52f, -3f, -0.57f, -3f, -2.12f)
                verticalLineToRelative(-6.43f)
                curveToRelative(0f, -1.16f, 0.73f, -2.2f, 1.81f, -2.59f)
                lineToRelative(7.17f, -2.6f)
                arcTo(2.25f, 2.25f, 0f, false, true, 18f, 7.26f)
                verticalLineToRelative(0.18f)
                lineToRelative(-1.5f, 0.54f)
                verticalLineToRelative(-0.72f)
                close()
                moveToRelative(3f, 2.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1f, 0.7f)
                verticalLineToRelative(6.79f)
                curveToRelative(0f, 0.31f, -0.2f, 0.6f, -0.5f, 0.7f)
                lineToRelative(-7.5f, 2.71f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1f, -0.7f)
                verticalLineToRelative(-6.78f)
                curveToRelative(0f, -0.32f, 0.2f, -0.6f, 0.5f, -0.7f)
                lineToRelative(7.5f, -2.72f)
                close()
                moveToRelative(2.5f, 0.7f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.02f, -2.11f)
                lineToRelative(-7.5f, 2.71f)
                arcTo(2.25f, 2.25f, 0f, false, false, 10f, 12.97f)
                verticalLineToRelative(6.78f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, 3.02f, 2.11f)
                lineToRelative(7.5f, -2.7f)
                arcTo(2.25f, 2.25f, 0f, false, false, 22f, 17.03f)
                verticalLineToRelative(-6.79f)
                close()
            }
        }.build()
        return _LayerDiagonal24!!
    }

@Suppress("ObjectPropertyName")
private var _LayerDiagonal24: ImageVector? = null

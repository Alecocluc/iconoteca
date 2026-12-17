package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayerDiagonal24: ImageVector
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
                moveTo(10.98f, 2.14f)
                arcTo(2.25f, 2.25f, 0f, false, true, 14f, 4.25f)
                verticalLineToRelative(0.18f)
                lineTo(7.47f, 6.79f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5f, 10.32f)
                verticalLineToRelative(5.55f)
                curveToRelative(-1.46f, 0.52f, -3f, -0.57f, -3f, -2.12f)
                verticalLineTo(7.67f)
                curveToRelative(0f, -1.37f, 0.86f, -2.6f, 2.14f, -3.06f)
                lineToRelative(6.84f, -2.47f)
                close()
                moveToRelative(4f, 3f)
                arcTo(2.25f, 2.25f, 0f, false, true, 18f, 7.25f)
                verticalLineToRelative(0.18f)
                lineTo(11.14f, 9.9f)
                arcTo(3.25f, 3.25f, 0f, false, false, 9f, 12.97f)
                verticalLineToRelative(5.9f)
                curveToRelative(-1.46f, 0.52f, -3f, -0.57f, -3f, -2.12f)
                verticalLineToRelative(-6.43f)
                curveToRelative(0f, -1.16f, 0.73f, -2.2f, 1.81f, -2.59f)
                lineToRelative(7.17f, -2.6f)
                close()
                moveToRelative(4f, 3f)
                arcTo(2.25f, 2.25f, 0f, false, true, 22f, 10.25f)
                verticalLineToRelative(6.79f)
                curveToRelative(0f, 0.94f, -0.6f, 1.79f, -1.48f, 2.11f)
                lineToRelative(-7.5f, 2.71f)
                arcTo(2.25f, 2.25f, 0f, false, true, 10f, 19.75f)
                verticalLineToRelative(-6.78f)
                curveToRelative(0f, -0.95f, 0.6f, -1.8f, 1.48f, -2.12f)
                lineToRelative(7.5f, -2.71f)
                close()
            }
        }.build()
        return _LayerDiagonal24!!
    }

@Suppress("ObjectPropertyName")
private var _LayerDiagonal24: ImageVector? = null

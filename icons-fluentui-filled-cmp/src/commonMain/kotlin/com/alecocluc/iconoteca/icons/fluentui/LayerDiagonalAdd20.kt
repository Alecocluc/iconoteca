package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LayerDiagonalAdd20: ImageVector
    get() {
        if (_LayerDiagonalAdd20 != null) {
            return _LayerDiagonalAdd20!!
        }
        _LayerDiagonalAdd20 = ImageVector.Builder(
            name = "LayerDiagonalAdd20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.45f, 2.1f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.05f, 1.3f)
                lineTo(5.42f, 5.82f)
                arcTo(2.25f, 2.25f, 0f, false, false, 4f, 7.91f)
                verticalLineToRelative(6f)
                curveToRelative(-0.97f, 0.35f, -2f, -0.37f, -2f, -1.41f)
                verticalLineTo(6.75f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.58f, -2.32f)
                lineToRelative(5.87f, -2.32f)
                close()
                moveToRelative(3f, 2f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.05f, 1.4f)
                verticalLineToRelative(0.1f)
                lineTo(9.26f, 7.68f)
                arcTo(2f, 2f, 0f, false, false, 8f, 9.54f)
                verticalLineToRelative(5.98f)
                lineToRelative(-0.95f, 0.37f)
                arcTo(1.5f, 1.5f, 0f, false, true, 5f, 14.5f)
                verticalLineTo(8.43f)
                arcToRelative(2f, 2f, 0f, false, true, 1.26f, -1.86f)
                lineToRelative(6.19f, -2.45f)
                close()
                moveTo(18f, 7.5f)
                verticalLineToRelative(3.1f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -7.4f, 7.4f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9f, 16.5f)
                verticalLineTo(9.88f)
                curveToRelative(0f, -0.62f, 0.38f, -1.17f, 0.95f, -1.4f)
                lineToRelative(6f, -2.37f)
                arcTo(1.5f, 1.5f, 0f, false, true, 18f, 7.5f)
                close()
                moveToRelative(2f, 8f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(15f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(15f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(16f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(16f)
                verticalLineToRelative(-1.5f)
                close()
            }
        }.build()
        return _LayerDiagonalAdd20!!
    }

@Suppress("ObjectPropertyName")
private var _LayerDiagonalAdd20: ImageVector? = null

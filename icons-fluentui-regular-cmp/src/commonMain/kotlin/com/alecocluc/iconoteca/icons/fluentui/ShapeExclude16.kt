package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShapeExclude16: ImageVector
    get() {
        if (_ShapeExclude16 != null) {
            return _ShapeExclude16!!
        }
        _ShapeExclude16 = ImageVector.Builder(
            name = "ShapeExclude16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 4f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-1f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4f)
                close()
                moveToRelative(1f, 2.56f)
                verticalLineToRelative(1.58f)
                lineTo(8.14f, 3f)
                horizontalLineTo(6.56f)
                lineTo(3f, 6.56f)
                close()
                moveTo(5.14f, 3f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(1.14f)
                lineTo(5.14f, 3f)
                close()
                moveToRelative(4.31f, 0.1f)
                lineTo(7.55f, 5f)
                horizontalLineTo(9.3f)
                lineToRelative(0.71f, -0.7f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, false, -0.55f, -0.9f)
                close()
                moveTo(5f, 7.57f)
                lineTo(3.1f, 9.45f)
                arcTo(1f, 1f, 0f, false, false, 4f, 10f)
                horizontalLineToRelative(0.3f)
                lineToRelative(0.7f, -0.7f)
                verticalLineTo(7.55f)
                close()
                moveTo(11.7f, 13f)
                horizontalLineToRelative(0.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineToRelative(-0.3f)
                lineTo(11.7f, 13f)
                close()
                moveToRelative(1.3f, -2.7f)
                verticalLineTo(8.7f)
                lineTo(8.7f, 13f)
                horizontalLineToRelative(1.6f)
                lineToRelative(2.7f, -2.7f)
                close()
                moveToRelative(0f, -3f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -0.45f, -0.84f)
                lineTo(11f, 7.71f)
                verticalLineTo(9f)
                curveToRelative(0f, 0.1f, 0f, 0.21f, -0.03f, 0.32f)
                lineTo(13f, 7.29f)
                close()
                moveToRelative(-3.68f, 3.67f)
                curveTo(9.22f, 11f, 9.1f, 11f, 9f, 11f)
                horizontalLineTo(7.7f)
                lineToRelative(-1.54f, 1.55f)
                arcTo(1f, 1f, 0f, false, false, 7f, 13f)
                horizontalLineToRelative(0.3f)
                lineToRelative(2.02f, -2.03f)
                close()
                moveTo(6f, 7f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(6f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
            }
        }.build()
        return _ShapeExclude16!!
    }

@Suppress("ObjectPropertyName")
private var _ShapeExclude16: ImageVector? = null

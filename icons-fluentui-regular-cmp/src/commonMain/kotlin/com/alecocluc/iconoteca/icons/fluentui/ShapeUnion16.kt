package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShapeUnion16: ImageVector
    get() {
        if (_ShapeUnion16 != null) {
            return _ShapeUnion16!!
        }
        _ShapeUnion16 = ImageVector.Builder(
            name = "ShapeUnion16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 2f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(7f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-1f)
                verticalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(1.14f, 1f)
                lineTo(3f, 5.14f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(1.14f)
                close()
                moveTo(3f, 6.56f)
                lineTo(6.56f, 3f)
                horizontalLineToRelative(1.58f)
                lineTo(3f, 8.14f)
                verticalLineTo(6.56f)
                close()
                moveTo(9.45f, 3.1f)
                arcTo(1f, 1f, 0f, false, true, 10f, 4f)
                verticalLineToRelative(0.3f)
                lineTo(4.3f, 10f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -0.9f, -0.55f)
                lineToRelative(6.35f, -6.34f)
                close()
                moveTo(10f, 5.7f)
                verticalLineTo(6f)
                horizontalLineToRelative(1.3f)
                lineTo(6f, 11.3f)
                verticalLineTo(10f)
                horizontalLineToRelative(-0.3f)
                lineTo(10f, 5.7f)
                close()
                moveToRelative(-3.84f, 6.84f)
                lineToRelative(6.39f, -6.39f)
                arcTo(1f, 1f, 0f, false, true, 13f, 7f)
                verticalLineToRelative(0.3f)
                lineTo(7.3f, 13f)
                horizontalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, true, -0.84f, -0.45f)
                close()
                moveTo(13f, 8.7f)
                verticalLineToRelative(1.58f)
                lineTo(10.3f, 13f)
                horizontalLineTo(8.7f)
                lineTo(13f, 8.7f)
                close()
                moveToRelative(0f, 3f)
                verticalLineTo(12f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-0.3f)
                lineToRelative(1.3f, -1.3f)
                close()
            }
        }.build()
        return _ShapeUnion16!!
    }

@Suppress("ObjectPropertyName")
private var _ShapeUnion16: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CubeTransparent: ImageVector
    get() {
        if (_CubeTransparent != null) {
            return _CubeTransparent!!
        }
        _CubeTransparent = ImageVector.Builder(
            name = "CubeTransparent",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(104f, 152f)
                verticalLineTo(104f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(48f)
                close()
                moveTo(32f, 53f)
                verticalLineToRelative(95f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(88f)
                verticalLineTo(99.31f)
                lineTo(38.83f, 50.14f)
                arcTo(4f, 4f, 0f, false, false, 32f, 53f)
                close()
                moveToRelative(188f, 51f)
                horizontalLineTo(168f)
                verticalLineToRelative(52.69f)
                lineToRelative(49.17f, 49.17f)
                arcTo(4f, 4f, 0f, false, false, 224f, 203f)
                verticalLineTo(108f)
                arcTo(4f, 4f, 0f, false, false, 220f, 104f)
                close()
                moveTo(152f, 36f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(53f)
                arcToRelative(4f, 4f, 0f, false, false, -2.83f, 6.83f)
                lineTo(99.31f, 88f)
                horizontalLineTo(152f)
                close()
                moveToRelative(60.49f, 45.17f)
                lineTo(174.83f, 43.51f)
                arcTo(4f, 4f, 0f, false, false, 168f, 46.34f)
                verticalLineTo(88f)
                horizontalLineToRelative(41.66f)
                arcTo(4f, 4f, 0f, false, false, 212.49f, 81.17f)
                close()
                moveTo(156.69f, 168f)
                horizontalLineTo(104f)
                verticalLineToRelative(52f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(95f)
                arcToRelative(4f, 4f, 0f, false, false, 2.83f, -6.83f)
                close()
                moveTo(43.51f, 174.83f)
                lineToRelative(37.66f, 37.66f)
                arcTo(4f, 4f, 0f, false, false, 88f, 209.66f)
                verticalLineTo(168f)
                horizontalLineTo(46.34f)
                arcTo(4f, 4f, 0f, false, false, 43.51f, 174.83f)
                close()
            }
        }.build()
        return _CubeTransparent!!
    }

@Suppress("ObjectPropertyName")
private var _CubeTransparent: ImageVector? = null

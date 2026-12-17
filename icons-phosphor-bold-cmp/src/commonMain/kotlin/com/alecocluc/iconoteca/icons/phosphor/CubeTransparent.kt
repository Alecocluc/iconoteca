package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CubeTransparent: ImageVector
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
                moveTo(224.5f, 95.53f)
                verticalLineToRelative(0f)
                lineToRelative(-64f, -64f)
                arcTo(12f, 12f, 0f, false, false, 152f, 28f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 40f)
                verticalLineTo(152f)
                arcToRelative(11.94f, 11.94f, 0f, false, false, 3f, 7.93f)
                curveToRelative(0.15f, 0.18f, 0.31f, 0.36f, 0.5f, 0.56f)
                lineToRelative(64f, 64f)
                horizontalLineToRelative(0f)
                arcTo(12f, 12f, 0f, false, false, 104f, 228f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(104f)
                arcTo(12f, 12f, 0f, false, false, 224.5f, 95.53f)
                close()
                moveTo(164f, 69f)
                lineToRelative(23f, 23f)
                horizontalLineTo(164f)
                close()
                moveTo(92f, 187f)
                lineTo(69f, 164f)
                horizontalLineTo(92f)
                close()
                moveToRelative(0f, -47f)
                horizontalLineTo(52f)
                verticalLineTo(69f)
                lineToRelative(40f, 40f)
                close()
                moveTo(69f, 52f)
                horizontalLineToRelative(71f)
                verticalLineTo(92f)
                horizontalLineTo(109f)
                close()
                moveToRelative(71f, 64f)
                verticalLineToRelative(24f)
                horizontalLineTo(116f)
                verticalLineTo(116f)
                close()
                moveToRelative(-24f, 88f)
                verticalLineTo(164f)
                horizontalLineToRelative(31f)
                lineToRelative(40f, 40f)
                close()
                moveToRelative(88f, -17f)
                lineToRelative(-40f, -40f)
                verticalLineTo(116f)
                horizontalLineToRelative(40f)
                close()
            }
        }.build()
        return _CubeTransparent!!
    }

@Suppress("ObjectPropertyName")
private var _CubeTransparent: ImageVector? = null

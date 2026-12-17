package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CubeTransparent: ImageVector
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
                moveTo(219.92f, 95.22f)
                arcToRelative(1.8f, 1.8f, 0f, false, false, -0.1f, -0.33f)
                arcToRelative(3.38f, 3.38f, 0f, false, false, -0.13f, -0.42f)
                arcToRelative(2.58f, 2.58f, 0f, false, false, -0.19f, -0.37f)
                curveToRelative(-0.06f, -0.11f, -0.11f, -0.22f, -0.17f, -0.32f)
                arcToRelative(3.62f, 3.62f, 0f, false, false, -0.5f, -0.6f)
                horizontalLineToRelative(0f)
                lineToRelative(-56f, -56f)
                horizontalLineToRelative(0f)
                arcToRelative(2.32f, 2.32f, 0f, false, false, -0.33f, -0.27f)
                arcTo(4f, 4f, 0f, false, false, 160f, 36f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(160f)
                arcToRelative(4f, 4f, 0f, false, false, 0.9f, 2.5f)
                arcToRelative(2.32f, 2.32f, 0f, false, false, 0.27f, 0.33f)
                lineToRelative(56f, 56f)
                arcTo(4f, 4f, 0f, false, false, 96f, 220f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(96f)
                arcTo(4.13f, 4.13f, 0f, false, false, 219.92f, 95.22f)
                close()
                moveTo(164f, 49.66f)
                lineTo(206.34f, 92f)
                horizontalLineTo(164f)
                close()
                moveTo(92f, 206.34f)
                lineTo(49.66f, 164f)
                horizontalLineTo(92f)
                close()
                moveTo(92f, 156f)
                horizontalLineTo(44f)
                verticalLineTo(49.66f)
                lineToRelative(48f, 48f)
                close()
                moveTo(49.66f, 44f)
                horizontalLineTo(156f)
                verticalLineTo(92f)
                horizontalLineTo(97.66f)
                close()
                moveTo(156f, 100f)
                verticalLineToRelative(56f)
                horizontalLineTo(100f)
                verticalLineTo(100f)
                close()
                moveTo(100f, 212f)
                verticalLineTo(164f)
                horizontalLineToRelative(58.34f)
                lineToRelative(48f, 48f)
                close()
                moveToRelative(112f, -5.66f)
                lineToRelative(-48f, -48f)
                verticalLineTo(100f)
                horizontalLineToRelative(48f)
                close()
            }
        }.build()
        return _CubeTransparent!!
    }

@Suppress("ObjectPropertyName")
private var _CubeTransparent: ImageVector? = null

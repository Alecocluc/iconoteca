package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PaintBrush: ImageVector
    get() {
        if (_PaintBrush != null) {
            return _PaintBrush!!
        }
        _PaintBrush = ImageVector.Builder(
            name = "PaintBrush",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 26f)
                curveToRelative(-20.8f, 0f, -44.11f, 11.41f, -69.3f, 33.9f)
                curveTo(136.62f, 76.06f, 121f, 94.9f, 110.3f, 109f)
                arcTo(58f, 58f, 0f, false, false, 34f, 164f)
                curveToRelative(0f, 32.07f, -20.43f, 46.39f, -21.35f, 47f)
                arcTo(6f, 6f, 0f, false, false, 16f, 222f)
                horizontalLineTo(92f)
                arcToRelative(58f, 58f, 0f, false, false, 55f, -76.3f)
                curveToRelative(14.08f, -10.67f, 32.92f, -26.32f, 49.08f, -44.4f)
                curveTo(218.59f, 76.11f, 230f, 52.8f, 230f, 32f)
                arcTo(6f, 6f, 0f, false, false, 224f, 26f)
                close()
                moveTo(92f, 210f)
                horizontalLineTo(30.65f)
                curveTo(37.92f, 200.85f, 46f, 185.78f, 46f, 164f)
                arcToRelative(46f, 46f, 0f, true, true, 46f, 46f)
                close()
                moveToRelative(29.49f, -95.91f)
                curveToRelative(3.6f, -4.67f, 7.88f, -10f, 12.71f, -15.69f)
                arcToRelative(78.17f, 78.17f, 0f, false, true, 23.4f, 23.4f)
                curveToRelative(-5.67f, 4.83f, -11f, 9.11f, -15.69f, 12.71f)
                arcTo(58.38f, 58.38f, 0f, false, false, 121.49f, 114.09f)
                close()
                moveToRelative(45.2f, -0.3f)
                arcToRelative(90.24f, 90.24f, 0f, false, false, -24.48f, -24.48f)
                curveTo(163.05f, 66.46f, 191f, 42f, 217.56f, 38.44f)
                curveTo(214f, 65f, 189.54f, 93f, 166.69f, 113.79f)
                close()
            }
        }.build()
        return _PaintBrush!!
    }

@Suppress("ObjectPropertyName")
private var _PaintBrush: ImageVector? = null

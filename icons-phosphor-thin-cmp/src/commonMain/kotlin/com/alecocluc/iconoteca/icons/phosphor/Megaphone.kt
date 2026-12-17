package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Megaphone: ImageVector
    get() {
        if (_Megaphone != null) {
            return _Megaphone!!
        }
        _Megaphone = ImageVector.Builder(
            name = "Megaphone",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 76f)
                horizontalLineTo(152.1f)
                curveToRelative(-2.19f, -0.11f, -54.55f, -3.38f, -104.38f, -45.17f)
                arcTo(12f, 12f, 0f, false, false, 28f, 40f)
                verticalLineTo(200f)
                arcToRelative(11.88f, 11.88f, 0f, false, false, 6.92f, 10.87f)
                arcTo(12.18f, 12.18f, 0f, false, false, 40f, 212f)
                arcToRelative(11.93f, 11.93f, 0f, false, false, 7.69f, -2.83f)
                curveToRelative(42.46f, -35.62f, 86.76f, -43.25f, 100.28f, -44.8f)
                verticalLineToRelative(36.29f)
                arcToRelative(12f, 12f, 0f, false, false, 5.34f, 10f)
                lineToRelative(11f, 7.33f)
                arcToRelative(12f, 12f, 0f, false, false, 18.28f, -7f)
                lineToRelative(12.49f, -47.09f)
                arcTo(44f, 44f, 0f, false, false, 192f, 76f)
                close()
                moveToRelative(-44f, 80.3f)
                curveToRelative(-13.53f, 1.35f, -60f, 8.62f, -105.42f, 46.75f)
                arcTo(4f, 4f, 0f, false, true, 36f, 200f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 2.3f, -3.62f)
                arcTo(4.32f, 4.32f, 0f, false, true, 40.05f, 36f)
                arcToRelative(3.88f, 3.88f, 0f, false, true, 2.53f, 1f)
                curveTo(88f, 75.09f, 134.47f, 82.36f, 148f, 83.71f)
                close()
                moveTo(174.87f, 209f)
                arcToRelative(4f, 4f, 0f, false, true, -6.1f, 2.36f)
                lineToRelative(-11f, -7.33f)
                arcToRelative(4f, 4f, 0f, false, true, -1.78f, -3.33f)
                verticalLineTo(164f)
                horizontalLineToRelative(30.8f)
                close()
                moveTo(192f, 156f)
                horizontalLineTo(156f)
                verticalLineTo(84f)
                horizontalLineToRelative(36f)
                arcToRelative(36f, 36f, 0f, false, true, 0f, 72f)
                close()
            }
        }.build()
        return _Megaphone!!
    }

@Suppress("ObjectPropertyName")
private var _Megaphone: ImageVector? = null

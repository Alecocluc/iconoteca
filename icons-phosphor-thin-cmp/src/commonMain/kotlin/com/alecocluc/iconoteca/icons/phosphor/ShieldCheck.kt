package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ShieldCheck: ImageVector
    get() {
        if (_ShieldCheck != null) {
            return _ShieldCheck!!
        }
        _ShieldCheck = ImageVector.Builder(
            name = "ShieldCheck",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 44f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 56f)
                verticalLineToRelative(58.77f)
                curveToRelative(0f, 86.87f, 73.54f, 115.7f, 88.28f, 120.6f)
                arcToRelative(11.65f, 11.65f, 0f, false, false, 7.44f, 0f)
                curveToRelative(14.74f, -4.9f, 88.28f, -33.73f, 88.28f, -120.6f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 208f, 44f)
                close()
                moveToRelative(4f, 70.79f)
                curveToRelative(0f, 81.38f, -69f, 108.41f, -82.8f, 113f)
                arcToRelative(3.53f, 3.53f, 0f, false, true, -2.4f, 0f)
                curveTo(113f, 223.2f, 44f, 196.17f, 44f, 114.79f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(-41.17f, -13.62f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 5.66f)
                lineToRelative(-56f, 56f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineToRelative(-24f, -24f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(112f, 154.34f)
                lineToRelative(53.17f, -53.17f)
                arcTo(4f, 4f, 0f, false, true, 170.83f, 101.17f)
                close()
            }
        }.build()
        return _ShieldCheck!!
    }

@Suppress("ObjectPropertyName")
private var _ShieldCheck: ImageVector? = null

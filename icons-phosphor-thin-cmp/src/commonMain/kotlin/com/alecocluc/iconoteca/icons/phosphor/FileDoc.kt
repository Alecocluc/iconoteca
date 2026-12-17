package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FileDoc: ImageVector
    get() {
        if (_FileDoc != null) {
            return _FileDoc!!
        }
        _FileDoc = ImageVector.Builder(
            name = "FileDoc",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(52f, 148f)
                horizontalLineTo(36f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(52f)
                arcToRelative(32f, 32f, 0f, false, false, 0f, -64f)
                close()
                moveToRelative(0f, 56f)
                horizontalLineTo(40f)
                verticalLineTo(156f)
                horizontalLineTo(52f)
                arcToRelative(24f, 24f, 0f, false, true, 0f, 48f)
                close()
                moveToRelative(166.77f, -6f)
                arcToRelative(4f, 4f, 0f, false, true, 0.12f, 5.66f)
                arcTo(26.11f, 26.11f, 0f, false, true, 200f, 212f)
                curveToRelative(-15.44f, 0f, -28f, -14.36f, -28f, -32f)
                reflectiveCurveToRelative(12.56f, -32f, 28f, -32f)
                arcToRelative(26.11f, 26.11f, 0f, false, true, 18.89f, 8.36f)
                arcToRelative(4f, 4f, 0f, true, true, -5.78f, 5.54f)
                arcTo(18.15f, 18.15f, 0f, false, false, 200f, 156f)
                curveToRelative(-11f, 0f, -20f, 10.77f, -20f, 24f)
                reflectiveCurveToRelative(9f, 24f, 20f, 24f)
                arcToRelative(18.15f, 18.15f, 0f, false, false, 13.11f, -5.9f)
                arcTo(4f, 4f, 0f, false, true, 218.77f, 198f)
                close()
                moveTo(128f, 148f)
                curveToRelative(-15.44f, 0f, -28f, 14.36f, -28f, 32f)
                reflectiveCurveToRelative(12.56f, 32f, 28f, 32f)
                reflectiveCurveToRelative(28f, -14.36f, 28f, -32f)
                reflectiveCurveTo(143.44f, 148f, 128f, 148f)
                close()
                moveToRelative(0f, 56f)
                curveToRelative(-11f, 0f, -20f, -10.77f, -20f, -24f)
                reflectiveCurveToRelative(9f, -24f, 20f, -24f)
                reflectiveCurveToRelative(20f, 10.77f, 20f, 24f)
                reflectiveCurveTo(139f, 204f, 128f, 204f)
                close()
                moveTo(48f, 116f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(92f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineToRelative(52f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, -1.17f, -2.83f)
                lineToRelative(-56f, -56f)
                arcTo(4f, 4f, 0f, false, false, 152f, 28f)
                horizontalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 44f, 40f)
                verticalLineToRelative(72f)
                arcTo(4f, 4f, 0f, false, false, 48f, 116f)
                close()
                moveTo(156f, 41.65f)
                lineTo(198.34f, 84f)
                horizontalLineTo(156f)
                close()
            }
        }.build()
        return _FileDoc!!
    }

@Suppress("ObjectPropertyName")
private var _FileDoc: ImageVector? = null

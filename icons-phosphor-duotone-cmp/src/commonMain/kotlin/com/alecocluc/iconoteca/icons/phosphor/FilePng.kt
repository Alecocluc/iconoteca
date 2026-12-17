package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FilePng: ImageVector
    get() {
        if (_FilePng != null) {
            return _FilePng!!
        }
        _FilePng = ImageVector.Builder(
            name = "FilePng",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 88f)
                horizontalLineTo(152f)
                verticalLineTo(32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(60f, 144f)
                horizontalLineTo(44f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(8f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, -56f)
                close()
                moveToRelative(0f, 40f)
                horizontalLineTo(52f)
                verticalLineTo(160f)
                horizontalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                close()
                moveToRelative(164f, 16.87f)
                arcToRelative(8f, 8f, 0f, false, true, -2.22f, 5.53f)
                arcTo(30.06f, 30.06f, 0f, false, true, 200f, 216f)
                curveToRelative(-17.64f, 0f, -32f, -16.15f, -32f, -36f)
                reflectiveCurveToRelative(14.36f, -36f, 32f, -36f)
                arcToRelative(29.45f, 29.45f, 0f, false, true, 16.48f, 5.11f)
                arcToRelative(8f, 8f, 0f, false, true, -9f, 13.27f)
                arcTo(13.21f, 13.21f, 0f, false, false, 200f, 160f)
                curveToRelative(-8.82f, 0f, -16f, 9f, -16f, 20f)
                reflectiveCurveToRelative(7.18f, 20f, 16f, 20f)
                arcToRelative(13.57f, 13.57f, 0f, false, false, 8f, -2.72f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                close()
                moveTo(156f, 152f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, true, -5.56f, 7.62f)
                arcTo(7.91f, 7.91f, 0f, false, true, 148f, 216f)
                arcToRelative(8f, 8f, 0f, false, true, -6.51f, -3.35f)
                lineTo(116f, 177f)
                verticalLineToRelative(31f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 14.51f, -4.65f)
                lineTo(140f, 183f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(48f, 120f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(40f)
                horizontalLineToRelative(88f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, -2.34f, -5.66f)
                lineToRelative(-56f, -56f)
                arcTo(8f, 8f, 0f, false, false, 152f, 24f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineToRelative(72f)
                arcTo(8f, 8f, 0f, false, false, 48f, 120f)
                close()
                moveTo(160f, 51.31f)
                lineTo(188.69f, 80f)
                horizontalLineTo(160f)
                close()
            }
        }.build()
        return _FilePng!!
    }

@Suppress("ObjectPropertyName")
private var _FilePng: ImageVector? = null

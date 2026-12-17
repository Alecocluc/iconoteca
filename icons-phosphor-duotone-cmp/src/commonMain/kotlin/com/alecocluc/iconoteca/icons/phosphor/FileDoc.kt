package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FileDoc: ImageVector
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
                moveTo(52f, 144f)
                horizontalLineTo(36f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(52f)
                arcToRelative(36f, 36f, 0f, false, false, 0f, -72f)
                close()
                moveToRelative(0f, 56f)
                horizontalLineTo(44f)
                verticalLineTo(160f)
                horizontalLineToRelative(8f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, 40f)
                close()
                moveToRelative(169.53f, -4.91f)
                arcToRelative(8f, 8f, 0f, false, true, 0.25f, 11.31f)
                arcTo(30.06f, 30.06f, 0f, false, true, 200f, 216f)
                curveToRelative(-17.65f, 0f, -32f, -16.15f, -32f, -36f)
                reflectiveCurveToRelative(14.35f, -36f, 32f, -36f)
                arcToRelative(30.06f, 30.06f, 0f, false, true, 21.78f, 9.6f)
                arcToRelative(8f, 8f, 0f, false, true, -11.56f, 11.06f)
                arcTo(14.24f, 14.24f, 0f, false, false, 200f, 160f)
                curveToRelative(-8.82f, 0f, -16f, 9f, -16f, 20f)
                reflectiveCurveToRelative(7.18f, 20f, 16f, 20f)
                arcToRelative(14.18f, 14.18f, 0f, false, false, 10.22f, -4.66f)
                arcTo(8f, 8f, 0f, false, true, 221.53f, 195.09f)
                close()
                moveTo(128f, 144f)
                curveToRelative(-17.64f, 0f, -32f, 16.15f, -32f, 36f)
                reflectiveCurveToRelative(14.36f, 36f, 32f, 36f)
                reflectiveCurveToRelative(32f, -16.15f, 32f, -36f)
                reflectiveCurveTo(145.64f, 144f, 128f, 144f)
                close()
                moveToRelative(0f, 56f)
                curveToRelative(-8.82f, 0f, -16f, -9f, -16f, -20f)
                reflectiveCurveToRelative(7.18f, -20f, 16f, -20f)
                reflectiveCurveToRelative(16f, 9f, 16f, 20f)
                reflectiveCurveTo(136.82f, 200f, 128f, 200f)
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
        return _FileDoc!!
    }

@Suppress("ObjectPropertyName")
private var _FileDoc: ImageVector? = null

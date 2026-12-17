package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.FileJpg: ImageVector
    get() {
        if (_FileJpg != null) {
            return _FileJpg!!
        }
        _FileJpg = ImageVector.Builder(
            name = "FileJpg",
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
                moveTo(120f, 144f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(8f)
                arcToRelative(28f, 28f, 0f, false, false, 0f, -56f)
                close()
                moveToRelative(0f, 40f)
                horizontalLineToRelative(-8f)
                verticalLineTo(160f)
                horizontalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                close()
                moveToRelative(96f, 0f)
                verticalLineToRelative(16.87f)
                arcToRelative(8f, 8f, 0f, false, true, -2.22f, 5.53f)
                arcTo(30.06f, 30.06f, 0f, false, true, 192f, 216f)
                curveToRelative(-17.64f, 0f, -32f, -16.15f, -32f, -36f)
                reflectiveCurveToRelative(14.36f, -36f, 32f, -36f)
                arcToRelative(29.38f, 29.38f, 0f, false, true, 16.48f, 5.12f)
                arcToRelative(8f, 8f, 0f, false, true, -9f, 13.26f)
                arcTo(13.21f, 13.21f, 0f, false, false, 192f, 160f)
                curveToRelative(-8.82f, 0f, -16f, 9f, -16f, 20f)
                reflectiveCurveToRelative(7.18f, 20f, 16f, 20f)
                arcToRelative(13.63f, 13.63f, 0f, false, false, 8f, -2.71f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(8f)
                arcTo(8f, 8f, 0f, false, true, 216f, 184f)
                close()
                moveTo(80f, 152f)
                verticalLineToRelative(38f)
                arcToRelative(26f, 26f, 0f, false, true, -52f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                arcToRelative(10f, 10f, 0f, false, false, 20f, 0f)
                verticalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(213.66f, 82.34f)
                lineToRelative(-56f, -56f)
                arcTo(8f, 8f, 0f, false, false, 152f, 24f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 40f)
                verticalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(40f)
                horizontalLineToRelative(88f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 213.66f, 82.34f)
                close()
                moveTo(160f, 80f)
                verticalLineTo(51.31f)
                lineTo(188.69f, 80f)
                close()
            }
        }.build()
        return _FileJpg!!
    }

@Suppress("ObjectPropertyName")
private var _FileJpg: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Files: ImageVector
    get() {
        if (_Files != null) {
            return _Files!!
        }
        _Files = ImageVector.Builder(
            name = "Files",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 72f)
                verticalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(176f)
                verticalLineTo(104f)
                lineTo(136f, 64f)
                horizontalLineTo(80f)
                verticalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(80f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(213.66f, 66.34f)
                lineToRelative(-40f, -40f)
                arcTo(8f, 8f, 0f, false, false, 168f, 24f)
                horizontalLineTo(88f)
                arcTo(16f, 16f, 0f, false, false, 72f, 40f)
                verticalLineTo(56f)
                horizontalLineTo(56f)
                arcTo(16f, 16f, 0f, false, false, 40f, 72f)
                verticalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(168f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(200f)
                horizontalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(72f)
                arcTo(8f, 8f, 0f, false, false, 213.66f, 66.34f)
                close()
                moveTo(168f, 216f)
                horizontalLineTo(56f)
                verticalLineTo(72f)
                horizontalLineToRelative(76.69f)
                lineTo(168f, 107.31f)
                verticalLineToRelative(84.53f)
                curveToRelative(0f, 0.06f, 0f, 0.11f, 0f, 0.16f)
                reflectiveCurveToRelative(0f, 0.1f, 0f, 0.16f)
                verticalLineTo(216f)
                close()
                moveToRelative(32f, -32f)
                horizontalLineTo(184f)
                verticalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, false, -2.34f, -5.66f)
                lineToRelative(-40f, -40f)
                arcTo(8f, 8f, 0f, false, false, 136f, 56f)
                horizontalLineTo(88f)
                verticalLineTo(40f)
                horizontalLineToRelative(76.69f)
                lineTo(200f, 75.31f)
                close()
                moveToRelative(-56f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(48f)
                arcTo(8f, 8f, 0f, false, true, 144f, 152f)
                close()
                moveToRelative(0f, 32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(48f)
                arcTo(8f, 8f, 0f, false, true, 144f, 184f)
                close()
            }
        }.build()
        return _Files!!
    }

@Suppress("ObjectPropertyName")
private var _Files: ImageVector? = null

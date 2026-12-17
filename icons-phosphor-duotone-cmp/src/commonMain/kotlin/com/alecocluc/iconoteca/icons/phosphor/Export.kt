package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Export: ImageVector
    get() {
        if (_Export != null) {
            return _Export!!
        }
        _Export = ImageVector.Builder(
            name = "Export",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 104f)
                verticalLineTo(216f)
                horizontalLineTo(48f)
                verticalLineTo(104f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 112f)
                verticalLineToRelative(96f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(56f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(112f)
                arcTo(16f, 16f, 0f, false, true, 56f, 96f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(56f)
                verticalLineToRelative(96f)
                horizontalLineTo(200f)
                verticalLineTo(112f)
                horizontalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(24f)
                arcTo(16f, 16f, 0f, false, true, 216f, 112f)
                close()
                moveTo(93.66f, 69.66f)
                lineTo(120f, 43.31f)
                verticalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(43.31f)
                lineToRelative(26.34f, 26.35f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, -11.32f)
                lineToRelative(-40f, -40f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-40f, 40f)
                arcTo(8f, 8f, 0f, false, false, 93.66f, 69.66f)
                close()
            }
        }.build()
        return _Export!!
    }

@Suppress("ObjectPropertyName")
private var _Export: ImageVector? = null

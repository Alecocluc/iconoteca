package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Images: ImageVector
    get() {
        if (_Images != null) {
            return _Images!!
        }
        _Images = ImageVector.Builder(
            name = "Images",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 36f)
                horizontalLineTo(80f)
                arcTo(20f, 20f, 0f, false, false, 60f, 56f)
                verticalLineTo(68f)
                horizontalLineTo(40f)
                arcTo(20f, 20f, 0f, false, false, 20f, 88f)
                verticalLineTo(200f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(184f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(180f)
                horizontalLineToRelative(12f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(56f)
                arcTo(20f, 20f, 0f, false, false, 216f, 36f)
                close()
                moveTo(84f, 60f)
                horizontalLineTo(212f)
                verticalLineToRelative(45.09f)
                lineToRelative(-3.23f, -3.23f)
                arcToRelative(20f, 20f, 0f, false, false, -28.28f, 0f)
                lineTo(165.31f, 117f)
                lineTo(130.14f, 81.86f)
                arcToRelative(20f, 20f, 0f, false, false, -28.28f, 0f)
                lineTo(84f, 99.72f)
                close()
                moveToRelative(96f, 136f)
                horizontalLineTo(44f)
                verticalLineTo(92f)
                horizontalLineTo(60f)
                verticalLineToRelative(68f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(180f)
                close()
                moveTo(84f, 156f)
                verticalLineTo(133.66f)
                lineToRelative(32f, -32f)
                lineToRelative(40.83f, 40.83f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineToRelative(20.83f, -20.83f)
                lineTo(212f, 139f)
                verticalLineToRelative(17f)
                close()
            }
        }.build()
        return _Images!!
    }

@Suppress("ObjectPropertyName")
private var _Images: ImageVector? = null

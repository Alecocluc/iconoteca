package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Images: ImageVector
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
                moveTo(216f, 44f)
                horizontalLineTo(72f)
                arcTo(12f, 12f, 0f, false, false, 60f, 56f)
                verticalLineTo(76f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 88f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(180f)
                horizontalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 216f, 44f)
                close()
                moveTo(68f, 56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(72.4f)
                lineToRelative(-16.89f, -16.89f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineToRelative(-22.83f, 22.83f)
                lineTo(116.49f, 87.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineTo(68f, 119f)
                close()
                moveTo(188f, 200f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(60f)
                verticalLineToRelative(84f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(188f)
                close()
                moveToRelative(28f, -28f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(130.34f)
                lineToRelative(37.17f, -37.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineToRelative(49.66f, 49.66f)
                arcToRelative(4f, 4f, 0f, false, false, 5.65f, 0f)
                lineToRelative(25.66f, -25.66f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineTo(220f, 139.71f)
                verticalLineTo(168f)
                arcTo(4f, 4f, 0f, false, true, 216f, 172f)
                close()
                moveTo(164f, 84f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 164f, 84f)
                close()
            }
        }.build()
        return _Images!!
    }

@Suppress("ObjectPropertyName")
private var _Images: ImageVector? = null

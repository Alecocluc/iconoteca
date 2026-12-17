package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Bag: ImageVector
    get() {
        if (_Bag != null) {
            return _Bag!!
        }
        _Bag = ImageVector.Builder(
            name = "Bag",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 68f)
                horizontalLineTo(172f)
                verticalLineTo(64f)
                arcToRelative(44f, 44f, 0f, false, false, -88f, 0f)
                verticalLineToRelative(4f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 80f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(80f)
                arcTo(12f, 12f, 0f, false, false, 216f, 68f)
                close()
                moveTo(92f, 64f)
                arcToRelative(36f, 36f, 0f, false, true, 72f, 0f)
                verticalLineToRelative(4f)
                horizontalLineTo(92f)
                close()
                moveTo(220f, 200f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(84f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(76f)
                horizontalLineToRelative(72f)
                verticalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(76f)
                horizontalLineToRelative(44f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _Bag!!
    }

@Suppress("ObjectPropertyName")
private var _Bag: ImageVector? = null

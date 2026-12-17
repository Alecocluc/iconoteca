package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Wall: ImageVector
    get() {
        if (_Wall != null) {
            return _Wall!!
        }
        _Wall = ImageVector.Builder(
            name = "Wall",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 44f)
                horizontalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 20f, 56f)
                verticalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 224f, 44f)
                close()
                moveTo(92f, 140f)
                verticalLineTo(116f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(24f)
                close()
                moveToRelative(-48f, 0f)
                verticalLineTo(116f)
                horizontalLineTo(68f)
                verticalLineToRelative(24f)
                close()
                moveToRelative(144f, -24f)
                horizontalLineToRelative(24f)
                verticalLineToRelative(24f)
                horizontalLineTo(188f)
                close()
                moveToRelative(24f, -24f)
                horizontalLineTo(140f)
                verticalLineTo(68f)
                horizontalLineToRelative(72f)
                close()
                moveTo(116f, 68f)
                verticalLineTo(92f)
                horizontalLineTo(44f)
                verticalLineTo(68f)
                close()
                moveTo(44f, 164f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(24f)
                horizontalLineTo(44f)
                close()
                moveToRelative(96f, 24f)
                verticalLineTo(164f)
                horizontalLineToRelative(72f)
                verticalLineToRelative(24f)
                close()
            }
        }.build()
        return _Wall!!
    }

@Suppress("ObjectPropertyName")
private var _Wall: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Wall: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 104f)
                horizontalLineTo(32f)
                verticalLineTo(56f)
                horizontalLineToRelative(96f)
                close()
                moveToRelative(48f, 0f)
                verticalLineToRelative(48f)
                horizontalLineTo(128f)
                verticalLineToRelative(48f)
                horizontalLineToRelative(96f)
                verticalLineTo(104f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 48f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(200f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(56f)
                arcTo(8f, 8f, 0f, false, false, 224f, 48f)
                close()
                moveTo(88f, 144f)
                verticalLineTo(112f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(32f)
                close()
                moveToRelative(-48f, 0f)
                verticalLineTo(112f)
                horizontalLineTo(72f)
                verticalLineToRelative(32f)
                close()
                moveToRelative(144f, -32f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(32f)
                horizontalLineTo(184f)
                close()
                moveToRelative(32f, -16f)
                horizontalLineTo(136f)
                verticalLineTo(64f)
                horizontalLineToRelative(80f)
                close()
                moveTo(120f, 64f)
                verticalLineTo(96f)
                horizontalLineTo(40f)
                verticalLineTo(64f)
                close()
                moveTo(40f, 160f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(32f)
                horizontalLineTo(40f)
                close()
                moveToRelative(96f, 32f)
                verticalLineTo(160f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(32f)
                close()
            }
        }.build()
        return _Wall!!
    }

@Suppress("ObjectPropertyName")
private var _Wall: ImageVector? = null

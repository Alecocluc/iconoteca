package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Copy: ImageVector
    get() {
        if (_Copy != null) {
            return _Copy!!
        }
        _Copy = ImageVector.Builder(
            name = "Copy",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 40f)
                verticalLineTo(168f)
                horizontalLineTo(168f)
                verticalLineTo(88f)
                horizontalLineTo(88f)
                verticalLineTo(40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 32f)
                horizontalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(80f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(176f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(40f)
                arcTo(8f, 8f, 0f, false, false, 216f, 32f)
                close()
                moveTo(160f, 208f)
                horizontalLineTo(48f)
                verticalLineTo(96f)
                horizontalLineTo(160f)
                close()
                moveToRelative(48f, -48f)
                horizontalLineTo(176f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(96f)
                verticalLineTo(48f)
                horizontalLineTo(208f)
                close()
            }
        }.build()
        return _Copy!!
    }

@Suppress("ObjectPropertyName")
private var _Copy: ImageVector? = null

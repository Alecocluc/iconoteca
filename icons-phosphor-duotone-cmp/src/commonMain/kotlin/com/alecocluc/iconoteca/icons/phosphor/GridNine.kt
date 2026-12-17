package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GridNine: ImageVector
    get() {
        if (_GridNine != null) {
            return _GridNine!!
        }
        _GridNine = ImageVector.Builder(
            name = "GridNine",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 64f)
                verticalLineTo(192f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(216f)
                arcTo(8f, 8f, 0f, false, true, 224f, 64f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 48f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 64f)
                verticalLineTo(192f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(216f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(64f)
                arcTo(16f, 16f, 0f, false, false, 216f, 48f)
                close()
                moveTo(104f, 144f)
                verticalLineTo(112f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(32f)
                close()
                moveToRelative(48f, 16f)
                verticalLineToRelative(32f)
                horizontalLineTo(104f)
                verticalLineTo(160f)
                close()
                moveTo(40f, 112f)
                horizontalLineTo(88f)
                verticalLineToRelative(32f)
                horizontalLineTo(40f)
                close()
                moveToRelative(64f, -16f)
                verticalLineTo(64f)
                horizontalLineToRelative(48f)
                verticalLineTo(96f)
                close()
                moveToRelative(64f, 16f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(32f)
                horizontalLineTo(168f)
                close()
                moveToRelative(48f, -16f)
                horizontalLineTo(168f)
                verticalLineTo(64f)
                horizontalLineToRelative(48f)
                close()
                moveTo(88f, 64f)
                verticalLineTo(96f)
                horizontalLineTo(40f)
                verticalLineTo(64f)
                close()
                moveTo(40f, 160f)
                horizontalLineTo(88f)
                verticalLineToRelative(32f)
                horizontalLineTo(40f)
                close()
                moveToRelative(176f, 32f)
                horizontalLineTo(168f)
                verticalLineTo(160f)
                horizontalLineToRelative(48f)
                verticalLineToRelative(32f)
                close()
            }
        }.build()
        return _GridNine!!
    }

@Suppress("ObjectPropertyName")
private var _GridNine: ImageVector? = null

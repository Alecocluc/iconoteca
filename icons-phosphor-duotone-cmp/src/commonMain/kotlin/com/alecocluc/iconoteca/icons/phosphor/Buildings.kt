package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Buildings: ImageVector
    get() {
        if (_Buildings != null) {
            return _Buildings!!
        }
        _Buildings = ImageVector.Builder(
            name = "Buildings",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(136f, 32f)
                verticalLineTo(216f)
                horizontalLineTo(40f)
                verticalLineTo(85.35f)
                arcToRelative(8f, 8f, 0f, false, true, 3.56f, -6.66f)
                lineToRelative(80f, -53.33f)
                arcTo(8f, 8f, 0f, false, true, 136f, 32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 208f)
                horizontalLineTo(224f)
                verticalLineTo(96f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(144f)
                verticalLineTo(32f)
                arcToRelative(16f, 16f, 0f, false, false, -24.88f, -13.32f)
                lineTo(39.12f, 72f)
                arcTo(16f, 16f, 0f, false, false, 32f, 85.34f)
                verticalLineTo(208f)
                horizontalLineTo(16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(240f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(208f, 96f)
                verticalLineTo(208f)
                horizontalLineTo(144f)
                verticalLineTo(96f)
                close()
                moveTo(48f, 85.34f)
                lineTo(128f, 32f)
                verticalLineTo(208f)
                horizontalLineTo(48f)
                close()
                moveTo(112f, 112f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(112f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                close()
                moveToRelative(-32f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(112f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                close()
                moveToRelative(0f, 56f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(32f, 0f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
            }
        }.build()
        return _Buildings!!
    }

@Suppress("ObjectPropertyName")
private var _Buildings: ImageVector? = null

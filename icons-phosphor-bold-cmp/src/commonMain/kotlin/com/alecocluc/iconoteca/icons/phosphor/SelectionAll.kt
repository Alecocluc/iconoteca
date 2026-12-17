package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.SelectionAll: ImageVector
    get() {
        if (_SelectionAll != null) {
            return _SelectionAll!!
        }
        _SelectionAll = ImageVector.Builder(
            name = "SelectionAll",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(100f, 40f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, -12f)
                horizontalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(112f)
                arcTo(12f, 12f, 0f, false, true, 100f, 40f)
                close()
                moveToRelative(44f, 164f)
                horizontalLineTo(112f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(208f, 28f)
                horizontalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(20f)
                verticalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 208f, 28f)
                close()
                moveToRelative(8f, 72f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(32f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineTo(112f)
                arcTo(12f, 12f, 0f, false, false, 216f, 100f)
                close()
                moveToRelative(0f, 72f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(20f)
                horizontalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(24f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(184f)
                arcTo(12f, 12f, 0f, false, false, 216f, 172f)
                close()
                moveTo(40f, 156f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(112f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(32f)
                arcTo(12f, 12f, 0f, false, false, 40f, 156f)
                close()
                moveToRelative(32f, 48f)
                horizontalLineTo(52f)
                verticalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(24f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(40f, 84f)
                arcTo(12f, 12f, 0f, false, false, 52f, 72f)
                verticalLineTo(52f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 48f)
                verticalLineTo(72f)
                arcTo(12f, 12f, 0f, false, false, 40f, 84f)
                close()
                moveTo(80f, 68f)
                horizontalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(80f)
                arcTo(12f, 12f, 0f, false, true, 80f, 68f)
                close()
                moveToRelative(12f, 96f)
                horizontalLineToRelative(72f)
                verticalLineTo(92f)
                horizontalLineTo(92f)
                close()
            }
        }.build()
        return _SelectionAll!!
    }

@Suppress("ObjectPropertyName")
private var _SelectionAll: ImageVector? = null

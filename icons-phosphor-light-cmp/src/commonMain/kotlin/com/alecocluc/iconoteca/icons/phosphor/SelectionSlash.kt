package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.SelectionSlash: ImageVector
    get() {
        if (_SelectionSlash != null) {
            return _SelectionSlash!!
        }
        _SelectionSlash = ImageVector.Builder(
            name = "SelectionSlash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(106f, 40f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(112f)
                arcTo(6f, 6f, 0f, false, true, 106f, 40f)
                close()
                moveToRelative(38f, 170f)
                horizontalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(208f, 34f)
                horizontalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(24f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, false, 208f, 34f)
                close()
                moveToRelative(8f, 72f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(112f)
                arcTo(6f, 6f, 0f, false, false, 216f, 106f)
                close()
                moveTo(40f, 150f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(32f)
                arcTo(6f, 6f, 0f, false, false, 40f, 150f)
                close()
                moveToRelative(32f, 60f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(24f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(52.44f, 36f)
                arcTo(6f, 6f, 0f, false, false, 43.56f, 44f)
                lineToRelative(160f, 176f)
                arcToRelative(6f, 6f, 0f, false, false, 8.88f, -8.08f)
                close()
            }
        }.build()
        return _SelectionSlash!!
    }

@Suppress("ObjectPropertyName")
private var _SelectionSlash: ImageVector? = null

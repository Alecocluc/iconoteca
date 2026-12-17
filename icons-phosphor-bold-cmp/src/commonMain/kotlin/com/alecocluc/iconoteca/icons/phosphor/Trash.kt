package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Trash: ImageVector
    get() {
        if (_Trash != null) {
            return _Trash!!
        }
        _Trash = ImageVector.Builder(
            name = "Trash",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 48f)
                horizontalLineTo(180f)
                verticalLineTo(36f)
                arcTo(28f, 28f, 0f, false, false, 152f, 8f)
                horizontalLineTo(104f)
                arcTo(28f, 28f, 0f, false, false, 76f, 36f)
                verticalLineTo(48f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(4f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(192f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(72f)
                horizontalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(100f, 36f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(48f)
                horizontalLineTo(100f)
                close()
                moveToRelative(88f, 168f)
                horizontalLineTo(68f)
                verticalLineTo(72f)
                horizontalLineTo(188f)
                close()
                moveTo(116f, 104f)
                verticalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveToRelative(48f, 0f)
                verticalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _Trash!!
    }

@Suppress("ObjectPropertyName")
private var _Trash: ImageVector? = null

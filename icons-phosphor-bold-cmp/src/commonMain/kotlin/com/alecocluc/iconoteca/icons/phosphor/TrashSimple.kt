package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.TrashSimple: ImageVector
    get() {
        if (_TrashSimple != null) {
            return _TrashSimple!!
        }
        _TrashSimple = ImageVector.Builder(
            name = "TrashSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 48f)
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
                moveTo(188f, 204f)
                horizontalLineTo(68f)
                verticalLineTo(72f)
                horizontalLineTo(188f)
                close()
                moveTo(76f, 20f)
                arcTo(12f, 12f, 0f, false, true, 88f, 8f)
                horizontalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(88f)
                arcTo(12f, 12f, 0f, false, true, 76f, 20f)
                close()
            }
        }.build()
        return _TrashSimple!!
    }

@Suppress("ObjectPropertyName")
private var _TrashSimple: ImageVector? = null

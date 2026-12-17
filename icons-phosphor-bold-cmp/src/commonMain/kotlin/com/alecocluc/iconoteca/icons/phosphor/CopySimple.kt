package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CopySimple: ImageVector
    get() {
        if (_CopySimple != null) {
            return _CopySimple!!
        }
        _CopySimple = ImageVector.Builder(
            name = "CopySimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 64f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, false, 28f, 76f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(180f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(76f)
                arcTo(12f, 12f, 0f, false, false, 180f, 64f)
                close()
                moveTo(168f, 204f)
                horizontalLineTo(52f)
                verticalLineTo(88f)
                horizontalLineTo(168f)
                close()
                moveTo(228f, 40f)
                verticalLineTo(180f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(52f)
                horizontalLineTo(76f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(216f)
                arcTo(12f, 12f, 0f, false, true, 228f, 40f)
                close()
            }
        }.build()
        return _CopySimple!!
    }

@Suppress("ObjectPropertyName")
private var _CopySimple: ImageVector? = null

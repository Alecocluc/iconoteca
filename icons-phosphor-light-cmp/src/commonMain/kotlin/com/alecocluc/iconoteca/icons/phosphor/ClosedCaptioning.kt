package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ClosedCaptioning: ImageVector
    get() {
        if (_ClosedCaptioning != null) {
            return _ClosedCaptioning!!
        }
        _ClosedCaptioning = ImageVector.Builder(
            name = "ClosedCaptioning",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 50f)
                horizontalLineTo(32f)
                arcTo(14f, 14f, 0f, false, false, 18f, 64f)
                verticalLineTo(192f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(224f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(64f)
                arcTo(14f, 14f, 0f, false, false, 224f, 50f)
                close()
                moveToRelative(2f, 142f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(32f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(64f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(224f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveTo(117.19f, 152.71f)
                arcToRelative(6f, 6f, 0f, false, true, -2.19f, 8.2f)
                arcToRelative(38f, 38f, 0f, true, true, 0f, -65.82f)
                arcToRelative(6f, 6f, 0f, true, true, -6f, 10.38f)
                arcToRelative(26f, 26f, 0f, true, false, 0f, 45.05f)
                arcTo(6f, 6f, 0f, false, true, 117.19f, 152.71f)
                close()
                moveToRelative(80f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, -2.19f, 8.2f)
                arcToRelative(38f, 38f, 0f, true, true, 0f, -65.82f)
                arcToRelative(6f, 6f, 0f, true, true, -6f, 10.38f)
                arcToRelative(26f, 26f, 0f, true, false, 0f, 45.05f)
                arcTo(6f, 6f, 0f, false, true, 197.19f, 152.71f)
                close()
            }
        }.build()
        return _ClosedCaptioning!!
    }

@Suppress("ObjectPropertyName")
private var _ClosedCaptioning: ImageVector? = null

package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CheckSquareOffset: ImageVector
    get() {
        if (_CheckSquareOffset != null) {
            return _CheckSquareOffset!!
        }
        _CheckSquareOffset = ImageVector.Builder(
            name = "CheckSquareOffset",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(228f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineTo(140f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(64f)
                verticalLineTo(52f)
                horizontalLineTo(52f)
                verticalLineToRelative(88f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, true, 48f, 28f)
                horizontalLineTo(208f)
                arcTo(20f, 20f, 0f, false, true, 228f, 48f)
                close()
                moveTo(128.49f, 151.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineTo(64f, 199f)
                lineTo(48.49f, 183.51f)
                arcToRelative(12f, 12f, 0f, true, false, -17f, 17f)
                lineToRelative(24f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 0f)
                lineToRelative(56f, -56f)
                arcTo(12f, 12f, 0f, false, false, 128.49f, 151.51f)
                close()
            }
        }.build()
        return _CheckSquareOffset!!
    }

@Suppress("ObjectPropertyName")
private var _CheckSquareOffset: ImageVector? = null

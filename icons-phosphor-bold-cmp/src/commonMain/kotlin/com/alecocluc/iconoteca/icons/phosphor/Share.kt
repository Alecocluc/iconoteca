package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Share: ImageVector
    get() {
        if (_Share != null) {
            return _Share!!
        }
        _Share = ImageVector.Builder(
            name = "Share",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232.49f, 112.49f)
                lineToRelative(-48f, 48f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(195f, 116f)
                horizontalLineTo(165f)
                arcToRelative(84f, 84f, 0f, false, false, -81.36f, 63f)
                arcToRelative(12f, 12f, 0f, true, true, -23.24f, -6f)
                arcTo(107.94f, 107.94f, 0f, false, true, 165f, 92f)
                horizontalLineTo(195f)
                lineTo(167.51f, 64.48f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineToRelative(48f, 48f)
                arcTo(12f, 12f, 0f, false, true, 232.49f, 112.49f)
                close()
                moveTo(192f, 204f)
                horizontalLineTo(44f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(192f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
            }
        }.build()
        return _Share!!
    }

@Suppress("ObjectPropertyName")
private var _Share: ImageVector? = null

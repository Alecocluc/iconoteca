package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowElbowLeftDown: ImageVector
    get() {
        if (_ArrowElbowLeftDown != null) {
            return _ArrowElbowLeftDown!!
        }
        _ArrowElbowLeftDown = ImageVector.Builder(
            name = "ArrowElbowLeftDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(236f, 64f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(92f)
                verticalLineTo(179f)
                lineToRelative(27.51f, -27.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineToRelative(-48f, 48f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineToRelative(-48f, -48f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, -17f)
                lineTo(68f, 179f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, true, 80f, 52f)
                horizontalLineTo(224f)
                arcTo(12f, 12f, 0f, false, true, 236f, 64f)
                close()
            }
        }.build()
        return _ArrowElbowLeftDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowLeftDown: ImageVector? = null

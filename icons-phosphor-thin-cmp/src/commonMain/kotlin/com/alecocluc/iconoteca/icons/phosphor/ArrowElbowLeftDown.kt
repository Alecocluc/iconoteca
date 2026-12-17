package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowElbowLeftDown: ImageVector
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
                moveTo(228f, 64f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(84f)
                verticalLineTo(198.34f)
                lineToRelative(41.17f, -41.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 5.66f)
                lineToRelative(-48f, 48f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineToRelative(-48f, -48f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(76f, 198.34f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(224f)
                arcTo(4f, 4f, 0f, false, true, 228f, 64f)
                close()
            }
        }.build()
        return _ArrowElbowLeftDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowLeftDown: ImageVector? = null

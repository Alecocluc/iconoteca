package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.ArrowElbowLeftDown: ImageVector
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
                moveTo(232f, 64f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(88f)
                verticalLineTo(188.69f)
                lineToRelative(34.34f, -34.35f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 11.32f)
                lineToRelative(-48f, 48f)
                arcToRelative(8f, 8f, 0f, false, true, -11.32f, 0f)
                lineToRelative(-48f, -48f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, -11.32f)
                lineTo(72f, 188.69f)
                verticalLineTo(64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(224f)
                arcTo(8f, 8f, 0f, false, true, 232f, 64f)
                close()
            }
        }.build()
        return _ArrowElbowLeftDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowLeftDown: ImageVector? = null

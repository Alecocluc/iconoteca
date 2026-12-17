package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowURightDown: ImageVector
    get() {
        if (_ArrowURightDown != null) {
            return _ArrowURightDown!!
        }
        _ArrowURightDown = ImageVector.Builder(
            name = "ArrowURightDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(218.83f, 178.83f)
                lineToRelative(-48f, 48f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, 0f)
                lineToRelative(-48f, -48f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, -5.66f)
                lineTo(164f, 214.34f)
                verticalLineTo(88f)
                arcTo(52f, 52f, 0f, false, false, 60f, 88f)
                verticalLineToRelative(88f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(88f)
                arcToRelative(60f, 60f, 0f, false, true, 120f, 0f)
                verticalLineTo(214.34f)
                lineToRelative(41.17f, -41.17f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 5.66f)
                close()
            }
        }.build()
        return _ArrowURightDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowURightDown: ImageVector? = null

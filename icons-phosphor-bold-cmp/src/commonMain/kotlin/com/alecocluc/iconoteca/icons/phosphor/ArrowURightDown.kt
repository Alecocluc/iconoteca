package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowURightDown: ImageVector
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
                moveTo(224.49f, 184.49f)
                lineToRelative(-48f, 48f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineToRelative(-48f, -48f)
                arcToRelative(12f, 12f, 0f, true, true, 17f, -17f)
                lineTo(156f, 195f)
                verticalLineTo(88f)
                arcToRelative(44f, 44f, 0f, false, false, -88f, 0f)
                verticalLineToRelative(88f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(88f)
                arcToRelative(68f, 68f, 0f, false, true, 136f, 0f)
                verticalLineTo(195f)
                lineToRelative(27.51f, -27.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                close()
            }
        }.build()
        return _ArrowURightDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowURightDown: ImageVector? = null

package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Th: ImageVector
    get() {
        if (_Th != null) {
            return _Th!!
        }
        _Th = ImageVector.Builder(
            name = "Th",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(384f, 96f)
                lineToRelative(0f, 64f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(64f, 0f)
                close()
                moveToRelative(0f, 128f)
                lineToRelative(0f, 64f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(64f, 0f)
                close()
                moveToRelative(0f, 128f)
                lineToRelative(0f, 64f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(64f, 0f)
                close()
                moveTo(256f, 288f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, 64f)
                close()
                moveToRelative(-64f, 64f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -64f)
                close()
                moveToRelative(-64f, -64f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, 64f)
                close()
                moveTo(64f, 352f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -64f)
                close()
                moveToRelative(0f, -192f)
                lineToRelative(0f, -64f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(-64f, 0f)
                close()
                moveToRelative(128f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(-64f, 0f)
                close()
                moveTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 32f)
                close()
            }
        }.build()
        return _Th!!
    }

@Suppress("ObjectPropertyName")
private var _Th: ImageVector? = null

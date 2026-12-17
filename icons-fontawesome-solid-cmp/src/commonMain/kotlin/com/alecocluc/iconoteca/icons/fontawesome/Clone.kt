package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Clone: ImageVector
    get() {
        if (_Clone != null) {
            return _Clone!!
        }
        _Clone = ImageVector.Builder(
            name = "Clone",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(288f, 448f)
                lineToRelative(-224f, 0f)
                lineToRelative(0f, -224f)
                lineToRelative(48f, 0f)
                lineToRelative(0f, -64f)
                lineToRelative(-48f, 0f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                lineTo(0f, 448f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(224f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -48f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, 48f)
                close()
                moveToRelative(-64f, -96f)
                lineToRelative(224f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -224f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(224f, 0f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                lineToRelative(0f, 224f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                close()
            }
        }.build()
        return _Clone!!
    }

@Suppress("ObjectPropertyName")
private var _Clone: ImageVector? = null

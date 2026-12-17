package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowUDownLeft: ImageVector
    get() {
        if (_ArrowUDownLeft != null) {
            return _ArrowUDownLeft!!
        }
        _ArrowUDownLeft = ImageVector.Builder(
            name = "ArrowUDownLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 112f)
                arcToRelative(64.07f, 64.07f, 0f, false, true, -64f, 64f)
                horizontalLineTo(88f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, -13.66f, 5.66f)
                lineToRelative(-48f, -48f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -11.32f)
                lineToRelative(48f, -48f)
                arcTo(8f, 8f, 0f, false, true, 88f, 120f)
                verticalLineToRelative(40f)
                horizontalLineToRelative(80f)
                arcToRelative(48f, 48f, 0f, false, false, 0f, -96f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(88f)
                arcTo(64.07f, 64.07f, 0f, false, true, 232f, 112f)
                close()
            }
        }.build()
        return _ArrowUDownLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUDownLeft: ImageVector? = null

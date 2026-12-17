package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowULeftUp: ImageVector
    get() {
        if (_ArrowULeftUp != null) {
            return _ArrowULeftUp!!
        }
        _ArrowULeftUp = ImageVector.Builder(
            name = "ArrowULeftUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(136f, 80f)
                horizontalLineTo(40f)
                lineTo(88f, 32f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 72f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(88f)
                arcToRelative(48f, 48f, 0f, false, true, -96f, 0f)
                verticalLineTo(88f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
                lineToRelative(-48f, -48f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-48f, 48f)
                arcTo(8f, 8f, 0f, false, false, 40f, 88f)
                horizontalLineTo(80f)
                verticalLineToRelative(80f)
                arcToRelative(64f, 64f, 0f, false, false, 128f, 0f)
                verticalLineTo(80f)
                arcTo(8f, 8f, 0f, false, false, 200f, 72f)
                close()
                moveTo(88f, 43.31f)
                lineTo(116.69f, 72f)
                horizontalLineTo(59.31f)
                close()
            }
        }.build()
        return _ArrowULeftUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowULeftUp: ImageVector? = null

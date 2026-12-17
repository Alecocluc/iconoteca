package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowElbowLeftUp: ImageVector
    get() {
        if (_ArrowElbowLeftUp != null) {
            return _ArrowElbowLeftUp!!
        }
        _ArrowElbowLeftUp = ImageVector.Builder(
            name = "ArrowElbowLeftUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(128f, 96f)
                horizontalLineTo(32f)
                lineTo(80f, 48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 184f)
                horizontalLineTo(88f)
                verticalLineTo(104f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
                lineToRelative(-48f, -48f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-48f, 48f)
                arcTo(8f, 8f, 0f, false, false, 32f, 104f)
                horizontalLineTo(72f)
                verticalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(224f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(80f, 59.31f)
                lineTo(108.69f, 88f)
                horizontalLineTo(51.31f)
                close()
            }
        }.build()
        return _ArrowElbowLeftUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowLeftUp: ImageVector? = null

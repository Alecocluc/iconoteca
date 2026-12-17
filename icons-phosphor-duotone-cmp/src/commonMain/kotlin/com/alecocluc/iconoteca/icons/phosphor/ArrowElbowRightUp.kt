package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowElbowRightUp: ImageVector
    get() {
        if (_ArrowElbowRightUp != null) {
            return _ArrowElbowRightUp!!
        }
        _ArrowElbowRightUp = ImageVector.Builder(
            name = "ArrowElbowRightUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 96f)
                horizontalLineTo(128f)
                lineToRelative(48f, -48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(229.66f, 90.34f)
                lineToRelative(-48f, -48f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-48f, 48f)
                arcTo(8f, 8f, 0f, false, false, 128f, 104f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(80f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(104f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
                close()
                moveTo(147.31f, 88f)
                lineTo(176f, 59.31f)
                lineTo(204.69f, 88f)
                close()
            }
        }.build()
        return _ArrowElbowRightUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowElbowRightUp: ImageVector? = null

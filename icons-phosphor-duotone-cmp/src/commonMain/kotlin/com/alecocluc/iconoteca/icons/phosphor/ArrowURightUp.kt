package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowURightUp: ImageVector
    get() {
        if (_ArrowURightUp != null) {
            return _ArrowURightUp!!
        }
        _ArrowURightUp = ImageVector.Builder(
            name = "ArrowURightUp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 80f)
                horizontalLineTo(120f)
                lineToRelative(48f, -48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(221.66f, 74.34f)
                lineToRelative(-48f, -48f)
                arcToRelative(8f, 8f, 0f, false, false, -11.32f, 0f)
                lineToRelative(-48f, 48f)
                arcTo(8f, 8f, 0f, false, false, 120f, 88f)
                horizontalLineToRelative(40f)
                verticalLineToRelative(80f)
                arcToRelative(48f, 48f, 0f, false, true, -96f, 0f)
                verticalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(88f)
                arcToRelative(64f, 64f, 0f, false, false, 128f, 0f)
                verticalLineTo(88f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 5.66f, -13.66f)
                close()
                moveTo(139.31f, 72f)
                lineTo(168f, 43.31f)
                lineTo(196.69f, 72f)
                close()
            }
        }.build()
        return _ArrowURightUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowURightUp: ImageVector? = null

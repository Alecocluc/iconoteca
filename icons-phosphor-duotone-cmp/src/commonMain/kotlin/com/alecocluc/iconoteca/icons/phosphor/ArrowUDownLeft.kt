package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ArrowUDownLeft: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(80f, 120f)
                verticalLineToRelative(96f)
                lineTo(32f, 168f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168f, 48f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(88f)
                arcToRelative(48f, 48f, 0f, false, true, 0f, 96f)
                horizontalLineTo(88f)
                verticalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, false, -13.66f, -5.66f)
                lineToRelative(-48f, 48f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 11.32f)
                lineToRelative(48f, 48f)
                arcTo(8f, 8f, 0f, false, false, 88f, 216f)
                verticalLineTo(176f)
                horizontalLineToRelative(80f)
                arcToRelative(64f, 64f, 0f, false, false, 0f, -128f)
                close()
                moveTo(72f, 196.69f)
                lineTo(43.31f, 168f)
                lineTo(72f, 139.31f)
                close()
            }
        }.build()
        return _ArrowUDownLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUDownLeft: ImageVector? = null

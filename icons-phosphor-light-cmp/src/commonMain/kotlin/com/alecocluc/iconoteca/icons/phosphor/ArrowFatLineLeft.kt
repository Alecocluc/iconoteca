package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ArrowFatLineLeft: ImageVector
    get() {
        if (_ArrowFatLineLeft != null) {
            return _ArrowFatLineLeft!!
        }
        _ArrowFatLineLeft = ImageVector.Builder(
            name = "ArrowFatLineLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 74f)
                horizontalLineTo(126f)
                verticalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, -10.24f, -4.24f)
                lineToRelative(-96f, 96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 8.48f)
                lineToRelative(96f, 96f)
                arcTo(6f, 6f, 0f, false, false, 126f, 224f)
                verticalLineTo(182f)
                horizontalLineToRelative(58f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(80f)
                arcTo(6f, 6f, 0f, false, false, 184f, 74f)
                close()
                moveToRelative(-6f, 96f)
                horizontalLineTo(120f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(33.51f)
                lineTo(32.49f, 128f)
                lineTo(114f, 46.49f)
                verticalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, 6f)
                horizontalLineToRelative(58f)
                close()
                moveToRelative(44f, -90f)
                verticalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(80f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
            }
        }.build()
        return _ArrowFatLineLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatLineLeft: ImageVector? = null

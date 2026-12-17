package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowFatLeft: ImageVector
    get() {
        if (_ArrowFatLeft != null) {
            return _ArrowFatLeft!!
        }
        _ArrowFatLeft = ImageVector.Builder(
            name = "ArrowFatLeft",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 68f)
                horizontalLineTo(132f)
                verticalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -20.49f, -8.48f)
                lineToRelative(-96f, 96f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                lineToRelative(96f, 96f)
                arcTo(12f, 12f, 0f, false, false, 132f, 224f)
                verticalLineTo(188f)
                horizontalLineToRelative(76f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(88f)
                arcTo(20f, 20f, 0f, false, false, 208f, 68f)
                close()
                moveToRelative(-4f, 96f)
                horizontalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(19f)
                lineTo(41f, 128f)
                lineToRelative(67f, -67f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(84f)
                close()
            }
        }.build()
        return _ArrowFatLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatLeft: ImageVector? = null

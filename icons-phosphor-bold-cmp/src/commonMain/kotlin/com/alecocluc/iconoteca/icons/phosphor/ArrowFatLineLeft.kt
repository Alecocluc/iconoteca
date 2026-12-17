package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowFatLineLeft: ImageVector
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
                moveTo(176f, 68f)
                horizontalLineTo(132f)
                verticalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, false, -20.49f, -8.49f)
                lineToRelative(-96f, 96f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                lineToRelative(96f, 96f)
                arcTo(12f, 12f, 0f, false, false, 132f, 224f)
                verticalLineTo(188f)
                horizontalLineToRelative(44f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(80f)
                arcTo(12f, 12f, 0f, false, false, 176f, 68f)
                close()
                moveToRelative(-12f, 96f)
                horizontalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(19f)
                lineTo(41f, 128f)
                lineToRelative(67f, -67f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(44f)
                close()
                moveToRelative(64f, -84f)
                verticalLineToRelative(96f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(80f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _ArrowFatLineLeft!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowFatLineLeft: ImageVector? = null

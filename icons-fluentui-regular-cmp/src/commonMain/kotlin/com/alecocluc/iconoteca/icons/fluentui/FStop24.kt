package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FStop24: ImageVector
    get() {
        if (_FStop24 != null) {
            return _FStop24!!
        }
        _FStop24 = ImageVector.Builder(
            name = "FStop24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.2f, 6.53f)
                arcTo(3.25f, 3.25f, 0f, false, true, 17.46f, 4f)
                lineToRelative(0.6f, 0.2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.49f, -1.4f)
                lineToRelative(-0.6f, -0.21f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, -6.23f, 3.69f)
                lineTo(11f, 10.5f)
                horizontalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(3.99f)
                lineToRelative(-0.78f, 4.58f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -4.77f, 2.3f)
                lineToRelative(-0.08f, -0.04f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.72f, 1.32f)
                lineToRelative(0.07f, 0.04f)
                arcToRelative(4.75f, 4.75f, 0f, false, false, 6.98f, -3.36f)
                lineToRelative(0.82f, -4.84f)
                horizontalLineToRelative(3.99f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-3.73f)
                lineToRelative(0.68f, -3.97f)
                close()
            }
        }.build()
        return _FStop24!!
    }

@Suppress("ObjectPropertyName")
private var _FStop24: ImageVector? = null

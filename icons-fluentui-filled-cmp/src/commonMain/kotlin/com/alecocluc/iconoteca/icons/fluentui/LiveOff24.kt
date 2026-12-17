package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LiveOff24: ImageVector
    get() {
        if (_LiveOff24 != null) {
            return _LiveOff24!!
        }
        _LiveOff24 = ImageVector.Builder(
            name = "LiveOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.22f, 2.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(18.5f, 18.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineToRelative(-8.33f, -8.33f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.83f, -1.84f)
                lineTo(8.68f, 9.75f)
                arcToRelative(4f, 4f, 0f, false, false, 0.48f, 5.08f)
                arcToRelative(1f, 1f, 0f, false, true, -1.41f, 1.41f)
                arcToRelative(6f, 6f, 0f, false, true, -0.5f, -7.92f)
                lineTo(5.84f, 6.9f)
                arcToRelative(8f, 8f, 0f, false, false, 0.5f, 10.76f)
                arcToRelative(1f, 1f, 0f, false, true, -1.41f, 1.41f)
                arcToRelative(10f, 10f, 0f, false, true, -0.51f, -13.6f)
                lineToRelative(-2.2f, -2.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
                moveToRelative(15.44f, 2.7f)
                arcToRelative(1f, 1f, 0f, false, true, 1.41f, 0f)
                arcToRelative(10f, 10f, 0f, false, true, 1.4f, 12.38f)
                lineToRelative(-1.45f, -1.46f)
                arcToRelative(8f, 8f, 0f, false, false, -1.36f, -9.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.41f)
                close()
                moveToRelative(-2.83f, 2.84f)
                arcToRelative(1f, 1f, 0f, false, true, 1.41f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, 1.28f, 6.58f)
                lineToRelative(-1.6f, -1.6f)
                arcToRelative(4f, 4f, 0f, false, false, -1.1f, -3.57f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.41f)
                close()
            }
        }.build()
        return _LiveOff24!!
    }

@Suppress("ObjectPropertyName")
private var _LiveOff24: ImageVector? = null

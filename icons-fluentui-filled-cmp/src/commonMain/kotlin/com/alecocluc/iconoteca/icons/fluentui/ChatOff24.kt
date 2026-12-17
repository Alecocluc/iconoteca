package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatOff24: ImageVector
    get() {
        if (_ChatOff24 != null) {
            return _ChatOff24!!
        }
        _ChatOff24 = ImageVector.Builder(
            name = "ChatOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(2.2f, 2.2f)
                arcToRelative(9.96f, 9.96f, 0f, false, false, -1.28f, 11.17f)
                lineToRelative(-1.11f, 4.29f)
                arcToRelative(0.85f, 0.85f, 0f, false, false, 1.04f, 1.04f)
                lineToRelative(4.29f, -1.12f)
                arcToRelative(9.96f, 9.96f, 0f, false, false, 11.16f, -1.28f)
                lineToRelative(2.2f, 2.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveToRelative(10.14f, 12.26f)
                lineToRelative(-0.07f, 0.01f)
                lineToRelative(-0.1f, 0.01f)
                horizontalLineToRelative(-4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(3.29f)
                lineToRelative(1.48f, 1.48f)
                close()
                moveTo(9.94f, 11f)
                horizontalLineTo(8.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.16f, -1.45f)
                lineTo(9.94f, 11f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.25f, 11f)
                horizontalLineToRelative(-1.07f)
                lineToRelative(6.3f, 6.3f)
                arcTo(10f, 10f, 0f, false, false, 6.7f, 3.52f)
                lineToRelative(5.98f, 5.98f)
                horizontalLineToRelative(2.67f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-0.1f)
                close()
            }
        }.build()
        return _ChatOff24!!
    }

@Suppress("ObjectPropertyName")
private var _ChatOff24: ImageVector? = null

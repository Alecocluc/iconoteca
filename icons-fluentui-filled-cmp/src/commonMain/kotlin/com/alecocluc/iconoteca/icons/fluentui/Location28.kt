package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Location28: ImageVector
    get() {
        if (_Location28 != null) {
            return _Location28!!
        }
        _Location28 = ImageVector.Builder(
            name = "Location28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.58f, 5.08f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, 14.84f, 14.84f)
                verticalLineToRelative(0.02f)
                lineToRelative(-5.51f, 5.29f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -3.82f, 0f)
                lineToRelative(-5.5f, -5.3f)
                horizontalLineToRelative(-0.01f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, 0f, -14.85f)
                close()
                moveTo(14f, 8.5f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
            }
        }.build()
        return _Location28!!
    }

@Suppress("ObjectPropertyName")
private var _Location28: ImageVector? = null

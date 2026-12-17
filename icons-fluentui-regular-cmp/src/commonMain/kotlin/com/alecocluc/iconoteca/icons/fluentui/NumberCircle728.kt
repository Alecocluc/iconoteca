package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.NumberCircle728: ImageVector
    get() {
        if (_NumberCircle728 != null) {
            return _NumberCircle728!!
        }
        _NumberCircle728 = ImageVector.Builder(
            name = "NumberCircle728",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 14f)
                arcToRelative(10.5f, 10.5f, 0f, true, true, 21f, 0f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, -21f, 0f)
                close()
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(9.75f, 8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(7f)
                arcToRelative(26.01f, 26.01f, 0f, false, false, -4.23f, 10.12f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.47f, 0.26f)
                arcToRelative(24.51f, 24.51f, 0f, false, true, 4.8f, -10.6f)
                lineToRelative(0.02f, -0.03f)
                arcTo(0.75f, 0.75f, 0f, false, false, 18.26f, 8f)
                horizontalLineToRelative(-8.5f)
                close()
            }
        }.build()
        return _NumberCircle728!!
    }

@Suppress("ObjectPropertyName")
private var _NumberCircle728: ImageVector? = null

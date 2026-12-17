package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Next16: ImageVector
    get() {
        if (_Next16 != null) {
            return _Next16!!
        }
        _Next16 = ImageVector.Builder(
            name = "Next16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -1f, 0f)
                verticalLineToRelative(11f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-11f)
                close()
                moveTo(2f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.58f, -0.81f)
                lineToRelative(7f, 4.96f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.63f)
                lineToRelative(-7f, 5.03f)
                arcToRelative(1f, 1f, 0f, false, true, -1.58f, -0.8f)
                verticalLineTo(3f)
                close()
                moveToRelative(8f, 4.96f)
                lineTo(3f, 3f)
                verticalLineToRelative(10f)
                lineToRelative(7f, -5.04f)
                close()
            }
        }.build()
        return _Next16!!
    }

@Suppress("ObjectPropertyName")
private var _Next16: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Flow24: ImageVector
    get() {
        if (_Flow24 != null) {
            return _Flow24!!
        }
        _Flow24 = ImageVector.Builder(
            name = "Flow24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 5.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
                moveToRelative(-3.94f, 1.78f)
                arcToRelative(4f, 4f, 0f, true, true, 0.02f, 1.52f)
                curveToRelative(-0.76f, 0.19f, -1.33f, 0.88f, -1.33f, 1.7f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 1.65f, -1.23f, 3f, -2.81f, 3.22f)
                arcToRelative(4f, 4f, 0f, true, true, -0.02f, -1.52f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 1.33f, -1.7f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -1.65f, 1.23f, -3f, 2.81f, -3.22f)
                close()
                moveTo(6f, 13.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 0f, -5f)
                close()
            }
        }.build()
        return _Flow24!!
    }

@Suppress("ObjectPropertyName")
private var _Flow24: ImageVector? = null

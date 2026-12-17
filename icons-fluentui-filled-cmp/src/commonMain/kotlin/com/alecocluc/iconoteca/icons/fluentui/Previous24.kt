package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Previous24: ImageVector
    get() {
        if (_Previous24 != null) {
            return _Previous24!!
        }
        _Previous24 = ImageVector.Builder(
            name = "Previous24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(3.75f)
                close()
                moveToRelative(18f, 1f)
                curveToRelative(0f, -1.4f, -1.58f, -2.24f, -2.74f, -1.44f)
                lineToRelative(-10.5f, 7.2f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, 2.87f)
                lineToRelative(10.5f, 7.3f)
                curveToRelative(1.15f, 0.81f, 2.74f, -0.02f, 2.74f, -1.43f)
                verticalLineTo(4.75f)
                close()
            }
        }.build()
        return _Previous24!!
    }

@Suppress("ObjectPropertyName")
private var _Previous24: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Next28: ImageVector
    get() {
        if (_Next28 != null) {
            return _Next28!!
        }
        _Next28 = ImageVector.Builder(
            name = "Next28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.5f, 3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(20.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(3.75f)
                close()
                moveTo(3f, 5.25f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 3.53f, -1.84f)
                lineToRelative(12.5f, 8.68f)
                curveToRelative(1.3f, 0.89f, 1.3f, 2.78f, 0.02f, 3.68f)
                lineToRelative(-12.5f, 8.81f)
                arcTo(2.25f, 2.25f, 0f, false, true, 3f, 22.75f)
                verticalLineTo(5.25f)
                close()
            }
        }.build()
        return _Next28!!
    }

@Suppress("ObjectPropertyName")
private var _Next28: ImageVector? = null

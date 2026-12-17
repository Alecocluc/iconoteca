package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Rhombus12: ImageVector
    get() {
        if (_Rhombus12 != null) {
            return _Rhombus12!!
        }
        _Rhombus12 = ImageVector.Builder(
            name = "Rhombus12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.67f, 2f)
                arcToRelative(1.33f, 1.33f, 0f, false, true, 1.23f, 1.85f)
                lineTo(8.72f, 9.08f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.39f, 0.92f)
                horizontalLineToRelative(-5f)
                arcTo(1.33f, 1.33f, 0f, false, true, 1.1f, 8.15f)
                lineToRelative(2.18f, -5.23f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4.67f, 2f)
                horizontalLineToRelative(5f)
                close()
                moveToRelative(-5f, 1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.46f, 0.3f)
                lineTo(2.03f, 8.55f)
                arcToRelative(0.33f, 0.33f, 0f, false, false, 0.3f, 0.46f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.46f, -0.3f)
                lineToRelative(2.18f, -5.24f)
                arcToRelative(0.33f, 0.33f, 0f, false, false, -0.3f, -0.46f)
                horizontalLineToRelative(-5f)
                close()
            }
        }.build()
        return _Rhombus12!!
    }

@Suppress("ObjectPropertyName")
private var _Rhombus12: ImageVector? = null

package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Agents12: ImageVector
    get() {
        if (_Agents12 != null) {
            return _Agents12!!
        }
        _Agents12 = ImageVector.Builder(
            name = "Agents12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0f, 1f)
                horizontalLineToRelative(-0.72f)
                lineTo(2f, 6f)
                lineToRelative(1.64f, 2.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.43f, 0.24f)
                horizontalLineToRelative(0.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.48f, -0.36f)
                lineTo(6.3f, 3.09f)
                arcTo(1.5f, 1.5f, 0f, false, true, 7.75f, 2f)
                horizontalLineToRelative(0.18f)
                curveToRelative(0.53f, 0f, 1.02f, 0.28f, 1.29f, 0.73f)
                lineToRelative(1.64f, 2.76f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.02f)
                lineToRelative(-1.79f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, -0.85f, 0.49f)
                horizontalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(0.72f)
                lineTo(10f, 6f)
                lineTo(8.36f, 3.24f)
                arcTo(0.5f, 0.5f, 0f, false, false, 7.93f, 3f)
                horizontalLineToRelative(-0.18f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.48f, 0.36f)
                lineTo(5.7f, 8.91f)
                arcTo(1.5f, 1.5f, 0f, false, true, 4.25f, 10f)
                horizontalLineToRelative(-0.18f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.29f, -0.73f)
                lineTo(1.14f, 6.5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.02f)
                lineToRelative(1.78f, -3f)
                arcTo(1f, 1f, 0f, false, true, 3.78f, 2f)
                horizontalLineToRelative(0.72f)
                close()
            }
        }.build()
        return _Agents12!!
    }

@Suppress("ObjectPropertyName")
private var _Agents12: ImageVector? = null

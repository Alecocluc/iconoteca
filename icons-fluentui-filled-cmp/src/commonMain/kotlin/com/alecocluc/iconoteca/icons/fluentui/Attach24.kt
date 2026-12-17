package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Attach24: ImageVector
    get() {
        if (_Attach24 != null) {
            return _Attach24!!
        }
        _Attach24 = ImageVector.Builder(
            name = "Attach24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 2f)
                arcToRelative(6f, 6f, 0f, false, true, 4.4f, 10.08f)
                lineToRelative(-0.2f, 0.2f)
                lineTo(11.49f, 21f)
                lineToRelative(-0.05f, 0.04f)
                lineToRelative(-0.06f, 0.05f)
                arcToRelative(3.71f, 3.71f, 0f, false, true, -6.15f, -2.82f)
                curveToRelative(0f, -0.9f, 0.33f, -1.76f, 0.9f, -2.42f)
                lineToRelative(0.15f, -0.17f)
                horizontalLineToRelative(0.01f)
                lineToRelative(7.3f, -7.31f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.41f)
                lineTo(7.7f, 17.1f)
                lineToRelative(-0.01f, 0.01f)
                arcToRelative(1.72f, 1.72f, 0f, false, false, 2.29f, 2.55f)
                lineToRelative(0.12f, -0.1f)
                lineToRelative(8.7f, -8.7f)
                lineToRelative(0.16f, -0.16f)
                arcToRelative(4f, 4f, 0f, false, false, -5.75f, -5.55f)
                lineToRelative(-0.16f, 0.16f)
                lineToRelative(-0.02f, 0.01f)
                lineToRelative(-9.32f, 9.33f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -1.41f)
                lineTo(11.6f, 3.9f)
                lineToRelative(0.05f, -0.04f)
                arcTo(5.98f, 5.98f, 0f, false, true, 16f, 2f)
                close()
            }
        }.build()
        return _Attach24!!
    }

@Suppress("ObjectPropertyName")
private var _Attach24: ImageVector? = null
